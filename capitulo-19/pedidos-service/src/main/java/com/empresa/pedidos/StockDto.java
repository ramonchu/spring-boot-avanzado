// Añadido: el texto lo da por hecho
package com.empresa.pedidos;

public record StockDto(Long productoId, int disponible, int reservado) {

    boolean hayDisponible(int cantidad) {
        return disponible >= cantidad;
    }
}
