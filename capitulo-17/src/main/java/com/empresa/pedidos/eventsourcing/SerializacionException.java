// Añadido: el texto lo da por hecho
package com.empresa.pedidos.eventsourcing;

public class SerializacionException extends RuntimeException {

    public SerializacionException(Throwable causa) {
        super(causa);
    }
}
