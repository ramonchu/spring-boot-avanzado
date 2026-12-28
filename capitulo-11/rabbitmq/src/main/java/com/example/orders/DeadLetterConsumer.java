// Apartado 11.6.5: Dead Letter Queue
package com.example.orders;

import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component @Slf4j
public class DeadLetterConsumer {
    @RabbitListener(queues = "orders.dlq",
        messageConverter = "#{new org"
            + ".springframework.amqp.support"
            + ".converter"
            + ".SimpleMessageConverter()}")
    public void handleDlq(Message message) {
        Map<String, ?> d = message
            .getMessageProperties()
            .getXDeathHeader().get(0);
        log.error("Mensaje en DLQ. " +
            "Razón: {}, Cola original: {}",
            d.get("reason"),
            d.get("queue"));
        // Alertar al equipo, persistir en BD
        // para análisis, etc.
    }
}
