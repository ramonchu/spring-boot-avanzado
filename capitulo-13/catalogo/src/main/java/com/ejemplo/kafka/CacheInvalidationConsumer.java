// Apartado 13.4.3: Invalidación basada en eventos
package com.ejemplo.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

// Consumidor en todas las instancias
@Component
@RequiredArgsConstructor
public class CacheInvalidationConsumer {

    private final CacheManager cacheManager;

    @KafkaListener(
        topics = "cache-invalidation",
        groupId = "cache-${random.uuid}")
    public void invalidar(String mensaje) {
        String[] partes = mensaje.split(":");
        Cache cache =
            cacheManager.getCache(partes[0]);
        if (cache != null) {
            cache.evict(
                Long.parseLong(partes[1]));
        }
    }
}
