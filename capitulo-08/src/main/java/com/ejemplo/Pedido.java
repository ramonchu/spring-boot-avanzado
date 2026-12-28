// Añadido: el texto lo da por hecho
package com.ejemplo;

public record Pedido(Long id, String clienteId, double total) {

    public Long getId() {
        return id;
    }

    public String getClienteId() {
        return clienteId;
    }

    public double getTotal() {
        return total;
    }
}
