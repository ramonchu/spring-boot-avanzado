// Apartado 11.7: El Outbox Pattern: atomicidad entre BD y mensajería
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.example.outbox;

import java.util.List;
import java.util.Map;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.data.domain.PageRequest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class OutboxPoller {

    private final OutboxRepository outboxRepo;
    private final KafkaTemplate<String, String> kafka;

    // El payload ya es JSON: se envía como texto, sin volver a serializarlo
    OutboxPoller(OutboxRepository outboxRepo, ProducerFactory<String, String> productores) {
        this.outboxRepo = outboxRepo;
        this.kafka = new KafkaTemplate<>(productores,
            Map.of(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class));
    }

    // --- Del libro, 11.7
    @Scheduled(fixedDelay = 1000)
    @Transactional
    public void publicarMensajesPendientes() {
        List<OutboxMessage> pendientes =
            outboxRepo.findByPublishedFalseOrderById(
                PageRequest.of(0, 100));
        for (OutboxMessage msg : pendientes) {
            kafka.send(msg.getTopic(),
                    msg.getMessageKey(),
                    msg.getPayload())
                .join();
            msg.setPublished(true);
        }
    }
    // --- Fin
}
