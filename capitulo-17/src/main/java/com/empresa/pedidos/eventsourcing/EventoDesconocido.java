// Añadido: el texto lo da por hecho
package com.empresa.pedidos.eventsourcing;

public class EventoDesconocido extends RuntimeException {

    public EventoDesconocido(Class<?> tipo) {
        super(tipo.getName());
    }
}
