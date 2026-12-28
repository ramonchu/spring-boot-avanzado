// Añadido: el texto lo da por hecho
package com.empresa.inventario;

public record StockDto(Long productoId, int disponible, int reservado) {
}
