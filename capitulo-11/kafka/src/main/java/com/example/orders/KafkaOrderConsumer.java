// Apartado 11.4.3: Productor y consumidor con KafkaTemplate
package com.example.orders;

import com.example.orders.event.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component @Slf4j
public class KafkaOrderConsumer {
    @KafkaListener(topics = "orders",
        groupId = "order-service")
    public void handle(OrderEvent e) {
        log.info("Orden {}", e.orderId());
    }
}
