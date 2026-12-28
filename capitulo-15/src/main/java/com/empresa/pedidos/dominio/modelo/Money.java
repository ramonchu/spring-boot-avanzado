// Añadido: el capítulo 16 desarrolla este objeto de valor.
package com.empresa.pedidos.dominio.modelo;

import java.math.BigDecimal;
import java.util.Currency;

public record Money(BigDecimal importe, Currency moneda) {

    public static final Money ZERO = new Money(BigDecimal.ZERO, Currency.getInstance("EUR"));

    public Money sumar(Money otro) {
        return new Money(importe.add(otro.importe), moneda);
    }

    public Money por(int cantidad) {
        return new Money(importe.multiply(BigDecimal.valueOf(cantidad)), moneda);
    }
}
