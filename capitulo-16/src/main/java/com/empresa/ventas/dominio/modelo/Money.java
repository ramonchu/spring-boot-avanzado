// Apartado 16.4.1: Entidades y Value Objects
package com.empresa.ventas.dominio.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

// Value Object: inmutable, igualdad
// por valor, no por referencia
public final class Money {

    private final BigDecimal importe;
    private final Currency moneda;
    public static final Money ZERO = new Money(
        BigDecimal.ZERO, Currency.getInstance("EUR"));

    public Money(BigDecimal importe,
                 Currency moneda) {
        if (importe.compareTo(
                BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "El importe no puede "
                + "ser negativo");
        }
        this.importe = importe;
        this.moneda = moneda;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public Currency getMoneda() {
        return moneda;
    }

    public Money sumar(Money otro) {
        validarMismaMoneda(otro);
        return new Money(
            this.importe.add(otro.importe),
            this.moneda);
    }

    private void validarMismaMoneda(
            Money otro) {
        if (!moneda.equals(otro.moneda)) {
            throw new IllegalArgumentException(
                "Monedas distintas");
        }
    }

    public Money aplicarDescuento(
            Porcentaje descuento) {
        BigDecimal factor = BigDecimal.ONE.subtract(
            descuento.valor().divide(new BigDecimal("100")));
        return new Money(
            this.importe.multiply(factor)
                .setScale(2,
                    RoundingMode.HALF_UP),
            this.moneda);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Money m))
            return false;
        return importe.compareTo(
                m.importe) == 0
            && moneda.equals(m.moneda);
    }

    @Override
    public int hashCode() {
        return Objects.hash(importe.stripTrailingZeros(), moneda);
    }
}
