// Añadido: prueba del apartado 11.7.
package com.example.outbox;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.kafka.test.utils.KafkaTestUtils;
import org.springframework.transaction.support.TransactionTemplate;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.ConfluentKafkaContainer;

@SpringBootTest
@Testcontainers
class OutboxIT {

    @Container
    @ServiceConnection
    static final ConfluentKafkaContainer KAFKA =
        new ConfluentKafkaContainer("confluentinc/cp-kafka:7.5.0");

    @Autowired
    OrderService orders;
    @Autowired
    SinOutboxService sinOutbox;
    @Autowired
    OutboxRepository outbox;
    @Autowired
    OrderRepository ordenes;
    @Autowired
    TransactionTemplate tx;

    // Hasta el final del topic
    static List<String> leidos() {
        var config = KafkaTestUtils.consumerProps(KAFKA.getBootstrapServers(), "prueba", "false");
        config.put("auto.offset.reset", "earliest");
        try (var consumidor = new KafkaConsumer<>(config, new StringDeserializer(),
                new StringDeserializer())) {
            consumidor.subscribe(List.of("orders"));
            var valores = new ArrayList<String>();
            KafkaTestUtils.getRecords(consumidor, Duration.ofSeconds(5))
                .forEach(r -> valores.add(r.value()));
            return valores;
        }
    }

    @Test
    void solo_se_publica_lo_confirmado() {
        orders.crearOrden(new OrderRequest("Ana"));
        tx.executeWithoutResult(estado -> {
            orders.crearOrden(new OrderRequest("Luis"));
            sinOutbox.crearOrden(new OrderRequest("Eva"));
            estado.setRollbackOnly();
        });
        await().atMost(Duration.ofSeconds(20)).untilAsserted(() -> {
            assertThat(outbox.findAll()).hasSize(1);
            assertThat(outbox.findAll().getFirst().isPublished()).isTrue();
        });
        assertThat(ordenes.findAll()).extracting(Order::getCustomer).containsExactly("Ana");
        // Sin outbox, el mensaje de una orden que no existe ya ha salido
        assertThat(leidos()).anyMatch(v -> v.contains("Ana")).anyMatch(v -> v.contains("Eva"))
            .noneMatch(v -> v.contains("Luis"));
    }
}
