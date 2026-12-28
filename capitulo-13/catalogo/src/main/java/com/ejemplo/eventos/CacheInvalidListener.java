// Apartado 13.4.3: Invalidación basada en eventos
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.eventos;

import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class CacheInvalidListener {

    private final CacheManager cacheManager;

    public CacheInvalidListener(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }

    // --- Del libro, 13.4.3
    @EventListener
    void handle(CacheInvalidEvent e) {
      Cache c = cacheManager
          .getCache(e.getCacheName());
      if (c != null) c.evict(e.getKey());
    }
    // --- Fin
}
