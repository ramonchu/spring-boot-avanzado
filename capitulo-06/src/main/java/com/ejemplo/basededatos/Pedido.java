// Añadido: el texto lo da por hecho
package com.ejemplo.basededatos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id @GeneratedValue
    private Long id;
    private Long userId;

    protected Pedido() {
    }

    public Pedido(Long userId) {
        this.userId = userId;
    }
}
