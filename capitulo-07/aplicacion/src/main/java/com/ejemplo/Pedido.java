// Añadido: el texto lo da por hecho
package com.ejemplo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String clienteId;
    private String estado;

    protected Pedido() {
    }

    public Pedido(String clienteId) {
        this(null, clienteId, "PENDIENTE");
    }

    public Pedido(Long id, String clienteId, String estado) {
        this.id = id;
        this.clienteId = clienteId;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public String getClienteId() {
        return clienteId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
