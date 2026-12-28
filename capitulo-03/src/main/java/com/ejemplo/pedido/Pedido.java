// Añadido: el texto lo da por hecho
package com.ejemplo.pedido;

public class Pedido {

    private final Long id;
    private String estado = "BORRADOR";

    public Pedido(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
