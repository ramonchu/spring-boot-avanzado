// Apartado 19.3.3: Idempotencia en APIs: por qué el POST no siempre es idempotente
package com.empresa.pagos;

import java.time.Duration;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Servidor: gestiona la idempotencia
@RestController
@RequestMapping("/api/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final PagoService service;
    private final IdempotencyStore store;

    @PostMapping("/cobrar")
    public ResponseEntity<PagoDto> cobrar(
            @RequestBody CobrarRequest req,
            @RequestHeader(
                value = "Idempotency-Key",
                required = false)
            String idempotencyKey) {

        if (idempotencyKey != null) {
            Optional<PagoDto> cached =
                store.get(idempotencyKey);
            if (cached.isPresent()) {
                // Reintento: devolver
                // resultado almacenado
                return ResponseEntity.ok(
                    cached.get());
            }
        }

        PagoDto resultado =
            service.cobrar(req);

        if (idempotencyKey != null) {
            store.put(
                idempotencyKey,
                resultado,
                Duration.ofHours(24));
        }

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(resultado);
    }
}
