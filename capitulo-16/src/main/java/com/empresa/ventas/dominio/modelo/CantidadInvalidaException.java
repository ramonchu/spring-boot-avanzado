// Añadido: el texto lo da por hecho
package com.empresa.ventas.dominio.modelo;

public class CantidadInvalidaException extends RuntimeException {

    public CantidadInvalidaException(int cantidad) {
        super("Cantidad no válida: " + cantidad);
    }
}
