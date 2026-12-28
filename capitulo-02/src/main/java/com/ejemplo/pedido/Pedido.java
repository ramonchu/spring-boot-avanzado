// Añadido: el texto lo da por hecho
package com.ejemplo.pedido;

import java.util.UUID;

public class Pedido {

    private final UUID id = UUID.randomUUID();
    private final String referencia;

    public Pedido(String referencia) {
        this.referencia = referencia;
    }

    public UUID getId() {
        return id;
    }

    public String getReferencia() {
        return referencia;
    }
}
