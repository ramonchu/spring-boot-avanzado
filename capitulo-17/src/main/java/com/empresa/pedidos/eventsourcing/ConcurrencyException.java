// Añadido: el texto lo da por hecho
package com.empresa.pedidos.eventsourcing;

public class ConcurrencyException extends RuntimeException {

    public ConcurrencyException(String agregadoId, long version, long esperada) {
        super("El agregado " + agregadoId + " va por la versión " + version
            + " y se esperaba la " + esperada);
    }
}
