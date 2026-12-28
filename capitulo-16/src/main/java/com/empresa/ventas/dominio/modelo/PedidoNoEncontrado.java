// Añadido: el texto lo da por hecho
package com.empresa.ventas.dominio.modelo;

public class PedidoNoEncontrado extends RuntimeException {

    public PedidoNoEncontrado(PedidoId id) {
        super("No existe el pedido " + id.valor());
    }
}
