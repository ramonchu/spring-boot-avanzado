// Añadido: prueba del apartado 11.5.2, con el registro de esquemas en memoria (mock://).
package com.example.orders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

import com.example.orders.OrderEvent;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.kafka.core.KafkaTemplate;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.ConfluentKafkaContainer;

@SpringBootTest(properties = "spring.kafka.properties.schema.registry.url=mock://pruebas")
@Testcontainers
@ExtendWith(OutputCaptureExtension.class)
class AvroIT {

    @Container
    @ServiceConnection
    static final ConfluentKafkaContainer KAFKA =
        new ConfluentKafkaContainer("confluentinc/cp-kafka:7.5.0");

    @Autowired
    KafkaTemplate<String, OrderEvent> kafka;

    @Test
    void enviar_y_recibir_en_avro(CapturedOutput salida) {
        kafka.send("orders-avro", new OrderEvent(42L, "Ana", 120.0));
        await().atMost(Duration.ofSeconds(30))
            .untilAsserted(() -> assertThat(salida).contains("Orden 42 de Ana"));
    }
}
