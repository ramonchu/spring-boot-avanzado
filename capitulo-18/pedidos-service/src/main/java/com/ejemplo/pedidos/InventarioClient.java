// Apartado 18.3.2: Eureka Server y Client
package com.ejemplo.pedidos;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class InventarioClient {

    private final RestClient client;

    public InventarioClient(
            RestClient.Builder builder) {
        this.client = builder
            .baseUrl("http://inventario-service")
            .build();
    }

    public StockDto consultarStock(
            Long productoId) {
        return client.get()
            .uri("/api/stock/{id}", productoId)
            .retrieve()
            .body(StockDto.class);
    }
}
