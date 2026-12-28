// Añadido: con nombre propio, porque inventarioClient ya es el bean de InventarioClientConfig.
package com.empresa.consumidor;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("clienteDeInventario")
@RequiredArgsConstructor
public class InventarioClient {

    private final InventarioHttpClient http;

    public StockDto consultarStock(Long productoId) {
        return http.consultarStock(productoId);
    }
}
