// Añadido: prueba de los apartados 13.3.3, 13.4.2 y 13.4.3.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

import com.ejemplo.catalogo.CatalogoApplication;
import com.ejemplo.catalogo.ProductService;
import com.ejemplo.kafka.CacheInvalidationConsumer;
import com.ejemplo.kafka.ProductoService;
import java.time.Duration;
import java.util.stream.Stream;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.ConfluentKafkaContainer;

class RedisKafkaIT {

    @Testcontainers
    abstract static class ConRedis {

        @Container
        @ServiceConnection(name = "redis")
        static final GenericContainer<?> REDIS =
            new GenericContainer<>("redis:7-alpine").withExposedPorts(6379);

        @Autowired
        ProductService productos;
        @Autowired
        StringRedisTemplate redis;

        long ttl() {
            redis.delete("products::1");
            productos.findById(1L);
            assertThat(productos.findById(1L).getName()).isEqualTo("Teclado");
            return redis.getExpire("products::1");
        }
    }

    @Nested
    @SpringBootTest(classes = {CatalogoApplication.class, com.ejemplo.redis.CacheConfig.class})
    class Redis extends ConRedis {

        @Test
        void treinta_minutos_para_los_productos() {
            assertThat(ttl()).isBetween(1790L, 1800L);
        }
    }

    @Nested
    @SpringBootTest(classes = {CatalogoApplication.class, com.ejemplo.jitter.CacheConfig.class})
    class Jitter extends ConRedis {

        @Test
        void cada_entrada_caduca_en_un_momento() {
            assertThat(Stream.generate(this::ttl).limit(20)).allMatch(t -> t >= 595 && t < 720)
                .anyMatch(t -> t > 602);
        }
    }

    @Nested
    @Testcontainers
    @SpringBootTest(classes = {CatalogoApplication.class, ProductoService.class,
        CacheInvalidationConsumer.class},
        properties = "spring.kafka.consumer.auto-offset-reset=earliest")
    class Kafka {

        @Container
        @ServiceConnection
        static final ConfluentKafkaContainer KAFKA =
            new ConfluentKafkaContainer("confluentinc/cp-kafka:7.5.0");

        @Autowired
        ProductService productos;
        @Autowired
        KafkaTemplate<String, String> kafka;
        @Autowired
        ProductoService escritor;
        @Autowired
        CacheManager caches;

        // Lo que haría otra instancia al cambiar el producto 2
        @Test
        void el_mensaje_vacia_la_cache_local() {
            productos.findById(2L);
            kafka.send("cache-invalidation", "products:2");
            await().atMost(Duration.ofSeconds(30)).untilAsserted(() ->
                assertThat(caches.getCache("products").get(2L)).isNull());
            escritor.actualizar(productos.findById(1L));
            assertThat(caches.getCache("products").get(1L)).isNull();
        }
    }
}
