// Añadido: versión breve del Money del capítulo 16; el Event Store lo guarda como JSON.
package com.empresa.pedidos.dominio;

import java.math.BigDecimal;
import java.util.Currency;

public record Money(BigDecimal importe, Currency moneda) {

    public static final Money ZERO = euros(BigDecimal.ZERO);

    public static Money euros(BigDecimal importe) {
        return new Money(importe, Currency.getInstance("EUR"));
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public Money sumar(Money otro) {
        return new Money(importe.add(otro.importe), moneda);
    }
}
