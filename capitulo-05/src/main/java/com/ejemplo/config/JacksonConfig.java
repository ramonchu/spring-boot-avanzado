// Apartado 5.3.1: Jackson y la personalización de ObjectMapper
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.config;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JacksonConfig {

    // --- Del libro, 5.3.1
    @Bean
    Jackson2ObjectMapperBuilderCustomizer
            jacksonCustomizer() {
        return b -> b
            .propertyNamingStrategy(
                PropertyNamingStrategies
                    .SNAKE_CASE)
            .featuresToDisable(
                SerializationFeature
                  .WRITE_DATES_AS_TIMESTAMPS);
    }
    // --- Fin
}
