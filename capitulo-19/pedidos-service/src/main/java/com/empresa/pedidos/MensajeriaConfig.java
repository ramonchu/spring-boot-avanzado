// Apartado 19.5.1: Bindings y binders
package com.empresa.pedidos;

import java.util.function.Consumer;
import java.util.function.Supplier;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class MensajeriaConfig {

    // Función que produce mensajes
    @Bean
    public Supplier<PedidoConfirmadoEvent>
            pedidoConfirmado() {
        return () -> null; // gestionado
    }                      // por el servicio

    // Función que consume mensajes
    @Bean
    public Consumer<StockReservadoEvent>
            stockReservado() {
        return event -> {
            log.info(
                "Stock reservado para {}",
                event.pedidoId());
        };
    }
}
