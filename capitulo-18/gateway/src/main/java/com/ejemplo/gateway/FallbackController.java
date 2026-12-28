// Añadido: el destino de fallbackUri.
package com.ejemplo.gateway;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @RequestMapping("/fallback/pedidos")
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    Map<String, String> pedidos() {
        return Map.of("error", "El servicio de pedidos no está disponible");
    }
}
