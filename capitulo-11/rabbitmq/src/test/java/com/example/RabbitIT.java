// Añadido: prueba de los apartados 11.3, 11.5 y 11.6.
package com.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

import com.example.ackmanual.AckManualApplication;
import com.example.orders.OrderProducer;
import com.example.orders.RabbitApplication;
import com.example.orders.event.OrderEvent;
import java.time.Duration;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessagePropertiesBuilder;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.RabbitMQContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@ExtendWith(OutputCaptureExtension.class)
class RabbitIT {

    @Testcontainers
    abstract static class Base {

        @Container
        @ServiceConnection
        static final RabbitMQContainer RABBIT = new RabbitMQContainer("rabbitmq:4-alpine");

        @Autowired
        OrderProducer productor;
        @Autowired
        RabbitTemplate rabbit;

        static void espera(CapturedOutput salida, String texto) {
            await().atMost(Duration.ofSeconds(20))
                .untilAsserted(() -> assertThat(salida).contains(texto));
        }
    }

    @Nested
    @SpringBootTest(classes = RabbitApplication.class)
    class Automatico extends Base {

        @Test
        void el_consumidor_recibe_la_orden(CapturedOutput salida) {
            productor.send(new OrderEvent(42L, "Ana", 120));
            espera(salida, "Orden 42");
        }

        @Test
        void lo_que_no_se_puede_leer_va_a_la_dlq(CapturedOutput salida) {
            rabbit.send("orders-ex", "orders.created", new Message("{".getBytes(),
                MessagePropertiesBuilder.newInstance().setContentType("application/json").build()));
            espera(salida, "Razón: rejected, Cola original: orders");
        }
    }

    @Nested
    @SpringBootTest(classes = AckManualApplication.class)
    class AckManual extends Base {

        @Test
        void reencola_lo_recuperable_y_descarta_lo_demas(CapturedOutput salida) {
            productor.send(new OrderEvent(1L, "Ana", 120));
            espera(salida, "Orden 1: fallo pasajero");
            espera(salida, "Orden 1 procesada");
            productor.send(new OrderEvent(-1L, "Ana", 120));
            espera(salida, "Razón: rejected, Cola original: orders");
        }
    }
}
