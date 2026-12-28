// Añadido: el texto lo da por hecho
package com.example.orders.idempotencia;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MensajeProcesado {

    @Id @GeneratedValue
    private Long id;
    @Column(unique = true)
    private String mensajeId;

    public MensajeProcesado(String mensajeId) {
        this.mensajeId = mensajeId;
    }
}
