// Añadido: otro grupo sobre el mismo topic, así que recibe todas las órdenes.
package com.example.orders.idempotencia;

import com.example.orders.event.OrderEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class IdempotentOrderConsumer {

    private final IdempotentOrderHandler handler;

    @KafkaListener(topics = "orders", groupId = "facturacion")
    void recibir(OrderEvent event) {
        if (event.total() < 0) {
            throw new IllegalArgumentException("Total negativo");
        }
        handler.handle(event);
    }
}
