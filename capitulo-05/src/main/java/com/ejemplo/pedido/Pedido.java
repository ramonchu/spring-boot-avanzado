// Añadido: el texto lo da por hecho
package com.ejemplo.pedido;

public class Pedido {

    private final Long id;
    private final String clienteId;

    public Pedido(Long id, String clienteId) {
        this.id = id;
        this.clienteId = clienteId;
    }

    public Long getId() {
        return id;
    }

    public String getClienteId() {
        return clienteId;
    }
}
