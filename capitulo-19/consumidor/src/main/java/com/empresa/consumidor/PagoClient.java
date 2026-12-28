// Apartado 19.3.3: Idempotencia en APIs: por qué el POST no siempre es idempotente
package com.empresa.consumidor;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

// Cliente: genera y envía idempotency key
@Service
public class PagoClient {

    private final RestClient client;

    public PagoClient(
            RestClient.Builder builder) {
        this.client = builder
            .baseUrl("http://pagos-service")
            .build();
    }

    public PagoDto cobrar(
            CobrarRequest request,
            String idempotencyKey) {
        return client.post()
            .uri("/api/pagos/cobrar")
            .header(
                "Idempotency-Key",
                idempotencyKey)
            .body(request)
            .retrieve()
            .body(PagoDto.class);
    }
}
