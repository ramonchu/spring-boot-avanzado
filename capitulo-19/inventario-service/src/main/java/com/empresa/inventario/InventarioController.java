// Añadido: la API REST a la que llama InventarioHttpClient (19.3.4).
package com.empresa.inventario;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventario")
@RequiredArgsConstructor
public class InventarioController {

    public record ReservaRequest(Long productoId, int cantidad) {
    }

    public record ReservaDto(Long reservaId) {
    }

    private final StockService stock;
    private final Map<Long, ReservaRequest> reservas = new ConcurrentHashMap<>();
    private final AtomicLong siguiente = new AtomicLong();

    @GetMapping("/{productoId}/stock")
    StockDto stock(@PathVariable Long productoId) {
        return stock.consultar(productoId);
    }

    @PostMapping("/reservar")
    ReservaDto reservar(@RequestBody ReservaRequest req) {
        stock.reservar(req.productoId(), req.cantidad());
        var id = siguiente.incrementAndGet();
        reservas.put(id, req);
        return new ReservaDto(id);
    }

    @DeleteMapping("/{productoId}/reserva/{reservaId}")
    void cancelar(@PathVariable Long productoId, @PathVariable Long reservaId) {
        var reserva = reservas.remove(reservaId);
        if (reserva != null) {
            stock.reservar(productoId, -reserva.cantidad());
        }
    }
}
