// Añadido: el texto lo da por hecho
package com.ejemplo.pedidos;

import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final InventarioService inventario;
    private final PedidoConfig config;

    @GetMapping("/stock/{productoId}")
    CompletableFuture<StockDto> stock(@PathVariable Long productoId) {
        return inventario.consultarStock(productoId);
    }

    @GetMapping("/max-lineas")
    int maxLineas() {
        return config.getMaxLineas();
    }
}
