// Apartado 18.6.4: El patrón Bulkhead: aislar fallos para que no se propaguen
package com.ejemplo.pedidos;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoOrchestrator {

    private final InventarioClient
        inventarioClient;
    private final PagoClient pagoClient;

    @Bulkhead(
        name = "inventario",
        type = Bulkhead.Type.SEMAPHORE)
    public StockDto consultarInventario(
            Long productoId) {
        return inventarioClient
            .consultarStock(productoId);
    }

    @Bulkhead(
        name = "pagos",
        type = Bulkhead.Type.THREADPOOL)
    public CompletableFuture<PagoDto>
            procesarPago(PagoRequest req) {
        return CompletableFuture
            .completedFuture(
                pagoClient.cobrar(req));
    }
}
