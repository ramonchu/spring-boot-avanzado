// Apartado 11.3.2: Productor y consumidor
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.example.ackmanual;

import com.example.orders.event.OrderEvent;
import com.rabbitmq.client.Channel;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ManualOrderConsumer {

    private final AtomicInteger intentos = new AtomicInteger();

    // --- Del libro, 11.3.2
    @RabbitListener(
        queues = "orders",
        ackMode = "MANUAL")
    public void handle(
            OrderEvent event,
            Channel channel,
            @Header(AmqpHeaders.DELIVERY_TAG)
            long tag) throws IOException {
        try {
            procesarOrden(event);
            channel.basicAck(tag, false);
        } catch (RecoverableException e) {
            // Rechazar y reencolar para reintento
            channel.basicNack(tag, false, true);
        } catch (Exception e) {
            // Rechazar sin reencolar (irá a DLQ)
            channel.basicNack(tag, false, false);
        }
    }
    // --- Fin

    // La orden 1 falla la primera vez; las negativas, siempre
    private void procesarOrden(OrderEvent event) {
        if (event.orderId() < 0) {
            throw new IllegalArgumentException("Orden no válida");
        }
        if (event.orderId() == 1 && intentos.incrementAndGet() == 1) {
            log.info("Orden 1: fallo pasajero");
            throw new RecoverableException();
        }
        log.info("Orden {} procesada", event.orderId());
    }
}
