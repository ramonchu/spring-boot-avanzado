// Apartado 11.4.3: Productor y consumidor con KafkaTemplate
package com.example.orders;

import com.example.orders.event.OrderEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class KafkaOrderProducer {
    private final KafkaTemplate<String,
        OrderEvent> kafka;
    public void send(OrderEvent e) {
        kafka.send("orders",
            e.orderId().toString(), e);
    }
}
