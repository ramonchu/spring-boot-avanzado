// Añadido: el texto lo da por hecho
package com.ejemplo.arranque;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class ServicioDescubrimiento {

    private final Map<String, String> instancias = new ConcurrentHashMap<>();

    public void registrar(String servicio, String host, int puerto) {
        instancias.put(servicio, host + ":" + puerto);
    }

    public String direccion(String servicio) {
        return instancias.get(servicio);
    }
}
