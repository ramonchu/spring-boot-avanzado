// Apartado 13.2.3: Configuración del CacheManager
// La misma caché, configurada en código en lugar de en application.yml.
package com.ejemplo.caffeine;

import com.github.benmanes.caffeine.cache.Caffeine;
import java.time.Duration;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration @EnableCaching
public class CacheConfig {
  @Bean @Primary
  public CacheManager cacheManager() {
    var m = new CaffeineCacheManager();
    m.setCaffeine(Caffeine.newBuilder()
        .maximumSize(1000)
        .expireAfterWrite(
            Duration.ofMinutes(10)));
    return m;
  }
}
