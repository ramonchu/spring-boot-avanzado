// Apartado 7.5.2: @DynamicPropertySource
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.contenedores;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.ConfluentKafkaContainer;

@SpringBootTest
@Testcontainers
class KafkaIT {

    // --- Del libro, 7.5.2
    @Container
    static ConfluentKafkaContainer kafka =
        new ConfluentKafkaContainer(
            "confluentinc/cp-kafka:7.5.0");

    @DynamicPropertySource
    static void kafkaProps(DynamicPropertyRegistry r) {
        r.add("spring.kafka.bootstrap-servers",
            kafka::getBootstrapServers);
    }
    // --- Fin

    @Autowired
    KafkaTemplate<String, String> template;

    @Test
    void acepta_un_mensaje() throws Exception {
        var envio = template.send("pedidos", "CLI-001").get(30, TimeUnit.SECONDS);
        assertThat(envio.getRecordMetadata().offset()).isZero();
    }
}
