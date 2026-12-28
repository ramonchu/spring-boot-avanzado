// Añadido: el texto lo da por hecho
package com.ejemplo;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StockService {

    public void reservar(List<LineaPedido> lineas) {
        if (lineas.stream().anyMatch(l -> l.getCantidad() > 100)) {
            throw new StockInsuficienteException();
        }
    }
}
