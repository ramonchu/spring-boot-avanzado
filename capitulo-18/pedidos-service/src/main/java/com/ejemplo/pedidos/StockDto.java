// Añadido: el texto lo da por hecho
package com.ejemplo.pedidos;

public record StockDto(Long productoId, int cantidad, boolean conocido) {

    static StockDto desconocido(Long productoId) {
        return new StockDto(productoId, 0, false);
    }
}
