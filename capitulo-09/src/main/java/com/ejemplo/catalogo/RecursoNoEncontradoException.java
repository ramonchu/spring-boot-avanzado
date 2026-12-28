// Añadido: el texto lo da por hecho
package com.ejemplo.catalogo;

public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
