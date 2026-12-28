// Apartado 19.3.4: Declarative clients con @HttpExchange
package com.empresa.consumidor;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

// Interfaz del cliente declarativo
@HttpExchange(
    url = "/api/inventario",
    accept = "application/json")
public interface InventarioHttpClient {

    @GetExchange("/{productoId}/stock")
    StockDto consultarStock(
        @PathVariable Long productoId);

    @PostExchange("/reservar")
    ReservaDto reservar(
        @RequestBody ReservaRequest req);

    @DeleteExchange(
        "/{productoId}/reserva/{reservaId}")
    void cancelarReserva(
        @PathVariable Long productoId,
        @PathVariable Long reservaId);
}
