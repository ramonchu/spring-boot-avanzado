// Añadido: con el stock en memoria.
package com.empresa.inventario.aplicacion;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class StockService {

    private final Map<Long, Integer> disponible = new ConcurrentHashMap<>(Map.of(1L, 10, 2L, 10));

    public void reservar(Long productoId, int cantidad) {
        disponible.merge(productoId, -cantidad, Integer::sum);
    }

    public int disponible(Long productoId) {
        return disponible.getOrDefault(productoId, 0);
    }
}
