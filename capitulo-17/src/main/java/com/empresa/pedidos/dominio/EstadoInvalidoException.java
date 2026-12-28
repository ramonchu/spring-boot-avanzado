// Añadido: el texto lo da por hecho
package com.empresa.pedidos.dominio;

public class EstadoInvalidoException extends RuntimeException {

    public EstadoInvalidoException(Long id, Estado estado) {
        super("El pedido " + id + " está " + estado);
    }
}
