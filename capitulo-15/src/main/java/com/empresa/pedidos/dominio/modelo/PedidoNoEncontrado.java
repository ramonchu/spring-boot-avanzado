// Añadido: el texto lo da por hecho
package com.empresa.pedidos.dominio.modelo;

public class PedidoNoEncontrado extends RuntimeException {

    public PedidoNoEncontrado(Long id) {
        super("No existe el pedido " + id);
    }
}
