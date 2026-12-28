// Añadido: el DTO que comparten ventas e inventario.
package com.empresa.integracion;

import java.util.List;

public record PedidoConfirmadoEvent(Long pedidoId, List<Linea> lineas) {

    public record Linea(Long productoId, int cantidad) {
    }
}
