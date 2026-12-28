// Apartado 13.3.3: Redis como caché distribuida
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.redis;

import java.time.Duration;
import java.util.Map;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext.SerializationPair;

@Configuration
public class CacheConfig {

    // --- Del libro, 13.3.3
    @Bean
    public RedisCacheManager cacheManager(
        RedisConnectionFactory cf) {
      var def = RedisCacheConfiguration
          .defaultCacheConfig()
          .entryTtl(Duration.ofMinutes(10))
          .serializeValuesWith(
            SerializationPair.fromSerializer(
              new GenericJackson2JsonRedisSerializer()));
      return RedisCacheManager.builder(cf)
          .cacheDefaults(def)
          .withInitialCacheConfigurations(
            Map.of("products", def.entryTtl(
                Duration.ofMinutes(30))))
          .build();
    }
    // --- Fin
}
