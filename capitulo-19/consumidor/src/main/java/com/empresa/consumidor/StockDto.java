// Añadido: el texto lo da por hecho
package com.empresa.consumidor;

public record StockDto(Long productoId, int disponible, int reservado,
        DisponibilidadEstimada estimacion) {

    static StockDto disponibilidad(Long productoId, DisponibilidadEstimada estimacion) {
        return new StockDto(productoId, 0, 0, estimacion);
    }
}
