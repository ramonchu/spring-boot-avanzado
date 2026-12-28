// Añadido: en memoria; con varias instancias, un almacén compartido como Redis.
package com.empresa.pagos;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class IdempotencyStore {

    private record Entrada(PagoDto pago, Instant caduca) {
    }

    private final Map<String, Entrada> entradas = new ConcurrentHashMap<>();

    public Optional<PagoDto> get(String clave) {
        return Optional.ofNullable(entradas.get(clave))
            .filter(e -> e.caduca().isAfter(Instant.now())).map(Entrada::pago);
    }

    public void put(String clave, PagoDto pago, Duration ttl) {
        entradas.put(clave, new Entrada(pago, Instant.now().plus(ttl)));
    }
}
