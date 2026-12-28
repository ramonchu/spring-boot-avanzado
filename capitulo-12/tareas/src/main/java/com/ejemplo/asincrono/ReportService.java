// Apartado 12.3.1: @Async y configuración del executor
package com.ejemplo.asincrono;

import java.util.concurrent.CompletableFuture;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class ReportService {
    @Async
    public CompletableFuture<byte[]>
            generarPdf(Long id) {
        return CompletableFuture
          .completedFuture(crearPdf(id));
    }

    // Añadido: falla con un id negativo
    private byte[] crearPdf(Long id) {
        if (id < 0) {
            throw new IllegalArgumentException("No existe el pedido " + id);
        }
        return ("%PDF " + id + " " + Thread.currentThread().getName()).getBytes();
    }
}
