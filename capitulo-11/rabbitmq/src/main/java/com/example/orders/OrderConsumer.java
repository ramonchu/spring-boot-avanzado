// Apartado 11.3.2: Productor y consumidor
package com.example.orders;

import com.example.orders.event.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component @Slf4j
public class OrderConsumer {
    @RabbitListener(queues = "orders")
    public void handle(OrderEvent e) {
        log.info("Orden {}", e.orderId());
    }
}
