// Añadido: el texto lo da por hecho
package com.empresa.ventas.dominio.modelo;

public class PedidoVacioException extends RuntimeException {

    public PedidoVacioException(PedidoId id) {
        super("El pedido " + id.valor() + " no tiene líneas");
    }
}
