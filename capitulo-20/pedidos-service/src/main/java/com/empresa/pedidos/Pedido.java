// Añadido: el texto lo da por hecho
package com.empresa.pedidos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pedidos")
@Getter
@NoArgsConstructor
public class Pedido {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String estado = "BORRADOR";

    public void confirmar() {
        if (!estado.equals("BORRADOR")) {
            throw new IllegalStateException("El pedido " + id + " está " + estado);
        }
        estado = "CONFIRMADO";
    }
}
