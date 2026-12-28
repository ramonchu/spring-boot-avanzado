// Añadido: el texto lo da por hecho
package com.ejemplo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Auditoria {

    @Id @GeneratedValue
    private Long id;
    private String accion;
    private Long entidadId;

    protected Auditoria() {
    }

    public Auditoria(String accion, Long entidadId) {
        this.accion = accion;
        this.entidadId = entidadId;
    }
}
