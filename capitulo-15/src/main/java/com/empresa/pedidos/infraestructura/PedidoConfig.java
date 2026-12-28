// Apartado 15.4.4: Wiring con Spring
package com.empresa.pedidos.infraestructura;

import com.empresa.pedidos.dominio.puerto.entrada.ConfirmarPedidoUseCase;
import com.empresa.pedidos.dominio.puerto.salida.NotificacionService;
import com.empresa.pedidos.dominio.puerto.salida.PedidoRepository;
import com.empresa.pedidos.dominio.servicio.PedidoApplicationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PedidoConfig {

    @Bean
    public ConfirmarPedidoUseCase
            confirmarPedidoUseCase(
                PedidoRepository repo,
                NotificacionService notif) {
        return new PedidoApplicationService(
            repo, notif);
    }
}
