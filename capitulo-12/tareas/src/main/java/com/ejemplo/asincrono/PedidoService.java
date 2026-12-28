// Apartado 12.3.2: Manejo de excepciones asíncronas
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.asincrono;

import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PedidoService {

    private final ReportService reportService;

    public CompletableFuture<byte[]> pdf(Long pedidoId) {
        return
            // --- Del libro, 12.3.2
            reportService.generarPdf(pedidoId)
                .handle((bytes, ex) -> {
                    if (ex != null) {
                        log.error("PDF fallido", ex);
                        return new byte[0];
                    }
                    return bytes;
                });
            // --- Fin
    }
}
