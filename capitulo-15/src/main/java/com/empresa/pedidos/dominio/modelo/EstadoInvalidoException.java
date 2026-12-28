// Añadido: el texto lo da por hecho
package com.empresa.pedidos.dominio.modelo;

public class EstadoInvalidoException extends RuntimeException {

    public EstadoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
