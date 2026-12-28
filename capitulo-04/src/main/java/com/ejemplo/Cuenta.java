// Añadido: el texto lo da por hecho
package com.ejemplo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity
public class Cuenta extends EntidadAuditable {

    @Id
    private Long id;
    private BigDecimal saldo;

    protected Cuenta() {
    }

    public Cuenta(Long id, BigDecimal saldo) {
        this.id = id;
        this.saldo = saldo;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }
}
