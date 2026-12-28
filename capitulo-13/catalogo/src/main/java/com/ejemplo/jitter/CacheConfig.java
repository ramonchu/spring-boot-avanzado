// Apartado 13.4.2: El efecto cache stampede y cómo mitigarlo
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.jitter;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext.SerializationPair;

@Configuration
public class CacheConfig {

    // --- Del libro, 13.4.2
    @Bean
    public CacheManager cacheManager(
            RedisConnectionFactory cf) {
        var def = RedisCacheConfiguration
            .defaultCacheConfig()
            .entryTtl((key, value) ->
                Duration.ofSeconds(600
                    + ThreadLocalRandom.current()
                        .nextInt(120)))
            .serializeValuesWith(
              SerializationPair.fromSerializer(
                new GenericJackson2JsonRedisSerializer()));
        // base: 10 min + 0..2 min por entrada
        return RedisCacheManager.builder(cf)
            .cacheDefaults(def).build();
    }
    // --- Fin
}
