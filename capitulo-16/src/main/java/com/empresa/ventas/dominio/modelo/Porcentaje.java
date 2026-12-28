// Apartado 16.4.1: Entidades y Value Objects
package com.empresa.ventas.dominio.modelo;

import java.math.BigDecimal;

// Value Object con record
// (inmutabilidad garantizada por el lenguaje)
public record Porcentaje(BigDecimal valor) {
    public Porcentaje {
        if (valor.compareTo(BigDecimal.ZERO) < 0
            || valor.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException(
                "Porcentaje debe estar entre 0 y 100");
        }
    }

    public static Porcentaje de(int valor) {
        return new Porcentaje(
            new BigDecimal(valor));
    }
}
