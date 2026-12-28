// Apartado 18.6.3: Fallback methods
package com.ejemplo.pedidos;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventarioService {

    private final InventarioClient client;

    @Retry(
        name = "inventario",
        fallbackMethod = "stockFallback")
    @CircuitBreaker(name = "inventario")
    @TimeLimiter(name = "inventario")
    public CompletableFuture<StockDto>
            consultarStock(Long productoId) {
        return CompletableFuture.supplyAsync(
            () -> client
                .consultarStock(productoId));
    }

    // El fallback devuelve disponibilidad
    // desconocida en lugar de un error
    private CompletableFuture<StockDto>
            stockFallback(
            Long productoId,
            Throwable ex) {
        return CompletableFuture
            .completedFuture(
                StockDto.desconocido(
                    productoId));
    }
}
