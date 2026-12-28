// Añadido: el texto lo da por hecho
package com.ejemplo.antipatron;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ServiceLocator {

    private static final Map<Class<?>, Object> SERVICIOS = new ConcurrentHashMap<>();

    private ServiceLocator() {
    }

    public static <T> void registrar(Class<T> tipo, T servicio) {
        SERVICIOS.put(tipo, servicio);
    }

    public static <T> T get(Class<T> tipo) {
        return tipo.cast(SERVICIOS.get(tipo));
    }
}
