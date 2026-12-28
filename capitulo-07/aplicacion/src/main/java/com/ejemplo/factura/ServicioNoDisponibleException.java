// Añadido: el texto lo da por hecho
package com.ejemplo.factura;

public class ServicioNoDisponibleException extends RuntimeException {

    public ServicioNoDisponibleException(Throwable causa) {
        super(causa);
    }
}
