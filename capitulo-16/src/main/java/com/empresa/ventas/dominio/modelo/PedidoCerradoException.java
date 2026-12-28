// Añadido: el texto lo da por hecho
package com.empresa.ventas.dominio.modelo;

public class PedidoCerradoException extends RuntimeException {

    public PedidoCerradoException(PedidoId id) {
        super("El pedido " + id.valor() + " ya no admite cambios");
    }
}
