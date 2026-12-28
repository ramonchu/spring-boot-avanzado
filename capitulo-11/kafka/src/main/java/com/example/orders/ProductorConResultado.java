// Apartado 11.4.3: Productor y consumidor con KafkaTemplate
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.example.orders;

import com.example.orders.event.OrderEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductorConResultado {

    private final KafkaTemplate<String, OrderEvent> kafka;

    // --- Del libro, 11.4.3
    public void send(OrderEvent event) {
        kafka.send("orders",
                event.orderId().toString(),
                event)
            .whenComplete((result, ex) -> {
                if (ex != null) {
                    log.error("Error al enviar " +
                        "mensaje para orden {}",
                        event.orderId(), ex);
                    // Activar mecanismo de fallback
                    // o alertar al sistema de monitorización
                } else {
                    log.debug("Mensaje enviado " +
                        "a partición {}",
                        result.getRecordMetadata()
                            .partition());
                }
            });
    }
    // --- Fin
}
