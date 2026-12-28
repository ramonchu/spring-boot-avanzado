// Apartado 8.2.1: Endpoints de salud y métricas
package com.ejemplo;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

@Component
public class CacheHealthIndicator
    implements HealthIndicator {
  private final CacheManager mgr;
  public CacheHealthIndicator(CacheManager m) {
    this.mgr = m;
  }
  @Override
  public Health health() {
    if (mgr.getCacheNames().isEmpty()) {
      return Health.down()
          .withDetail("msg", "Sin cachés")
          .build();
    }
    return Health.up()
        .withDetail("count",
            mgr.getCacheNames().size())
        .build();
  }
}
