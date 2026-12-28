// Añadido: el texto lo da por hecho
package com.ejemplo;

public class ConflictoActualizacionException extends RuntimeException {

    public ConflictoActualizacionException(String mensaje) {
        super(mensaje);
    }
}
