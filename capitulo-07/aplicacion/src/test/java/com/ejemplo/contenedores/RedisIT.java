// Apartado 7.5.2: @DynamicPropertySource
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.contenedores;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest
@Testcontainers
class RedisIT {

    // --- Del libro, 7.5.2
    @Container
    static GenericContainer<?> redis =
        new GenericContainer<>("redis:7-alpine")
            .withExposedPorts(6379);

    @DynamicPropertySource
    static void redisProps(DynamicPropertyRegistry r) {
        r.add("spring.data.redis.host", redis::getHost);
        r.add("spring.data.redis.port",
            () -> redis.getMappedPort(6379));
    }
    // --- Fin

    @Autowired
    StringRedisTemplate template;

    @Test
    void guarda_y_lee() {
        template.opsForValue().set("clave", "valor");
        assertThat(template.opsForValue().get("clave")).isEqualTo("valor");
    }
}
