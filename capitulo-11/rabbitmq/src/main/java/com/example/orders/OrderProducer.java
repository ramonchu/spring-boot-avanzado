// Apartado 11.3.2: Productor y consumidor
package com.example.orders;

import com.example.orders.event.OrderEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class OrderProducer {
    private final RabbitTemplate rabbit;
    public void send(OrderEvent event) {
        rabbit.convertAndSend(
            RabbitConfig.EX,
            "orders.created", event);
    }
}
