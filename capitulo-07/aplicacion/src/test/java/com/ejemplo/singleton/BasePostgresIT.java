// Apartado 7.5.1: Testcontainers para dependencias externas
package com.ejemplo.singleton;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Testcontainers;

// Clase base compartida por todos los IT de base de datos
@SpringBootTest
@Testcontainers
public abstract class BasePostgresIT {

    static final PostgreSQLContainer<?> POSTGRES;

    static {
        POSTGRES = new PostgreSQLContainer<>(
            "postgres:16-alpine")
            .withReuse(true); // reutiliza el contenedor entre ejecuciones
        POSTGRES.start();
    }

    @DynamicPropertySource
    static void configurarPostgres(
            DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url",
            POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username",
            POSTGRES::getUsername);
        registry.add("spring.datasource.password",
            POSTGRES::getPassword);
    }
}
