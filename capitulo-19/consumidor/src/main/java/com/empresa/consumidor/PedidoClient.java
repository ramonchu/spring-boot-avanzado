// Apartado 19.3.1: RestClient y WebClient
package com.empresa.consumidor;

import com.empresa.PedidoNoEncontrado;
import java.util.List;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class PedidoClient {

    private final RestClient client;

    public PedidoClient(
            RestClient.Builder builder) {
        this.client = builder
            .baseUrl(
                "http://pedidos-service")
            .build();
    }

    public PedidoDto obtener(Long id) {
        return client.get()
            .uri("/api/pedidos/{id}", id)
            .retrieve()
            .onStatus(
                HttpStatus.NOT_FOUND::equals,
                (req, res) -> {
                    throw new PedidoNoEncontrado(
                        id);
                })
            .body(PedidoDto.class);
    }

    public List<PedidoDto>
            listar(String estado) {
        return client.get()
            .uri(u -> u
                .path("/api/pedidos")
                .queryParam("estado", estado)
                .build())
            .retrieve()
            .body(new ParameterizedTypeReference<
                List<PedidoDto>>() {});
    }
}
