// Añadido: prueba del apartado 20.5.4 con el aviso de Vault simulado.
package com.empresa.pedidos;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import com.zaxxer.hikari.HikariDataSource;
import java.time.Duration;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.vault.core.lease.SecretLeaseContainer;
import org.springframework.vault.core.lease.domain.Lease;
import org.springframework.vault.core.lease.domain.RequestedSecret;
import org.springframework.vault.core.lease.event.LeaseListener;
import org.springframework.vault.core.lease.event.SecretLeaseCreatedEvent;

class RotacionTest {

    @Test
    void las_credenciales_nuevas_llegan_al_pool() {
        var vault = mock(SecretLeaseContainer.class);
        try (var pool = new HikariDataSource()) {
            pool.setJdbcUrl("jdbc:h2:mem:vault");
            new VaultCredentialsRotator(vault, pool).registrar();

            var oyente = ArgumentCaptor.forClass(LeaseListener.class);
            verify(vault).addLeaseListener(oyente.capture());
            verify(vault).addRequestedSecret(
                RequestedSecret.rotating("database/creds/pedidos-app"));

            oyente.getValue().onLeaseEvent(new SecretLeaseCreatedEvent(
                RequestedSecret.rotating("database/creds/pedidos-app"),
                Lease.of("l1", Duration.ofHours(1), true),
                Map.of("username", "v-pedidos-1", "password", "nueva")));
            assertThat(pool.getCredentials().getUsername()).isEqualTo("v-pedidos-1");
            assertThat(pool.getCredentials().getPassword()).isEqualTo("nueva");
        }
    }
}
