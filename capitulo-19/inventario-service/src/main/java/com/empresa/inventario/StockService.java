// Añadido: con diez unidades de cada producto, en memoria.
package com.empresa.inventario;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class StockService {

    private final Map<Long, Integer> reservados = new ConcurrentHashMap<>();

    public StockDto consultar(long productoId) {
        int reservado = reservados.getOrDefault(productoId, 0);
        return new StockDto(productoId, 10 - reservado, reservado);
    }

    public void reservar(long productoId, int cantidad) {
        reservados.merge(productoId, cantidad, Integer::sum);
    }
}
