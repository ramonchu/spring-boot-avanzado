// Apartado 11.6.5: Dead Letter Queue
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.example.orders;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class KafkaConfig {

    // --- Del libro, 11.6.5
    // Kafka DLT
    @Bean DefaultErrorHandler errorHandler(
            KafkaTemplate<String, Object> t) {
        return new DefaultErrorHandler(
            new DeadLetterPublishingRecoverer(t),
            new FixedBackOff(1000L, 2L));
    }
    // --- Fin
}
