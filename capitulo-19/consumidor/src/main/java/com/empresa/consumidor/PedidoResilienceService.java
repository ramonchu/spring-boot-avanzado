// Apartado 19.6.1: Reintentos, timeouts y fallbacks
package com.empresa.consumidor;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoResilienceService {

    private final InventarioClient client;

    @Retry(
        name = "inventario",
        fallbackMethod = "stockDefault")
    @CircuitBreaker(name = "inventario")
    public StockDto consultarStock(
            Long productoId) {
        return client
            .consultarStock(productoId);
    }

    private StockDto stockDefault(
            Long productoId,
            Exception ex) {
        // Fallback: asumir stock suficiente
        // para no bloquear el flujo
        return StockDto.disponibilidad(
            productoId,
            DisponibilidadEstimada.PROBABLE);
    }
}
