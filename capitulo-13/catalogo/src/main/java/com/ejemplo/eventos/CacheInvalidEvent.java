// Añadido: el texto lo da por hecho
package com.ejemplo.eventos;

public class CacheInvalidEvent {

    private final String cacheName;
    private final Object key;

    public CacheInvalidEvent(String cacheName, Object key) {
        this.cacheName = cacheName;
        this.key = key;
    }

    public String getCacheName() {
        return cacheName;
    }

    public Object getKey() {
        return key;
    }
}
