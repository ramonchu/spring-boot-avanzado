// Añadido: el texto lo da por hecho
package com.empresa.ventas.dominio.modelo;

public class EstadoInvalidoException extends RuntimeException {

    public EstadoInvalidoException(PedidoId id, Estado estado) {
        super("El pedido " + id.valor() + " está " + estado);
    }
}
