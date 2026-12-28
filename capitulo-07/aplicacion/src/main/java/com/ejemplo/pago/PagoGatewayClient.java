// Añadido: con RestTemplateBuilder y rootUri, como explica el apartado 7.3.4.
package com.ejemplo.pago;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

@Component
public class PagoGatewayClient {

    private final RestTemplate http;

    public PagoGatewayClient(RestTemplateBuilder builder) {
        this.http = builder.rootUri("https://pasarela.ejemplo.com").build();
    }

    public PagoRespuesta procesar(PagoRequest request) {
        try {
            return http.postForObject("/pagos", request, PagoRespuesta.class);
        } catch (ResourceAccessException e) {
            throw new GatewayException(e);
        }
    }
}
