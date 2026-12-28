// Añadido: el cliente que se prueba contra el stub del proveedor.
package com.ejemplo.producto;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ProductoClient {

    private final RestClient http;

    public ProductoClient(RestClient.Builder builder,
            @Value("${productos.url:http://localhost:8080}") String url) {
        this.http = builder.baseUrl(url).build();
    }

    public ProductoDto buscar(Long id) {
        return http.get().uri("/api/productos/{id}", id).retrieve().body(ProductoDto.class);
    }
}
