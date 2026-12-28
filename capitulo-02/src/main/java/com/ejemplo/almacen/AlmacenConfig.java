// Apartado 2.6.1: Anotaciones @Conditional
package com.ejemplo.almacen;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AlmacenConfig {

    @Bean
    @ConditionalOnProperty(
        name = "app.storage.type",
        havingValue = "s3"
    )
    public AlmacenService s3Storage() {
        return new S3AlmacenService();
    }

    @Bean
    @ConditionalOnProperty(
        name = "app.storage.type",
        havingValue = "local",
        matchIfMissing = true
    )
    public AlmacenService localStorage() {
        return new LocalAlmacenService();
    }
}
