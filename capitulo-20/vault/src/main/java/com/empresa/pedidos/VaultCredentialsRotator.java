// Apartado 20.5.4: Rotación automática de credenciales
package com.empresa.pedidos;

import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.util.Credentials;
import jakarta.annotation.PostConstruct;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.vault.core.lease.SecretLeaseContainer;
import org.springframework.vault.core.lease.domain.RequestedSecret;
import org.springframework.vault.core.lease.event.SecretLeaseCreatedEvent;
import org.springframework.vault.core.lease.event.SecretLeaseEvent;

@Component
@RequiredArgsConstructor
public class VaultCredentialsRotator {

    private static final String RUTA =
        "database/creds/pedidos-app";

    private final SecretLeaseContainer vault;
    private final HikariDataSource pool;

    @PostConstruct
    public void registrar() {
        vault.addLeaseListener(this::aplicar);
        vault.addRequestedSecret(
            RequestedSecret.rotating(RUTA));
    }

    private void aplicar(
            SecretLeaseEvent evento) {
        if (!(evento instanceof
                SecretLeaseCreatedEvent nuevas)
                || !RUTA.equals(evento
                    .getSource().getPath())) {
            return;
        }
        Map<String, Object> datos =
            nuevas.getSecrets();
        // Usuario y contraseña a la vez:
        // ninguna conexión mezcla los dos
        pool.setCredentials(Credentials.of(
            (String) datos.get("username"),
            (String) datos.get("password")));
        // Las conexiones abiertas se
        // sustituyen al quedar libres
        if (pool.getHikariPoolMXBean()
                != null) {
            pool.getHikariPoolMXBean()
                .softEvictConnections();
        }
    }
}
