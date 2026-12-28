// Apartado 11.2.1: Publicación y escucha de eventos
package com.example.orders;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component @Slf4j
public class NotificationListener {
    @EventListener
    public void on(OrderCreatedEvent e) {
        log.info("Orden {}", e.orderId());
    }
}
