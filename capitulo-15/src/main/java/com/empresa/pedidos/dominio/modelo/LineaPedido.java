// Añadido: el texto lo da por hecho
package com.empresa.pedidos.dominio.modelo;

public record LineaPedido(String producto, Money precio, int cantidad) {

    public Money subtotal() {
        return precio.por(cantidad);
    }
}
