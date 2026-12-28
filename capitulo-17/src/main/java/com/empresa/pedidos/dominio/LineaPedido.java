// Añadido: el texto lo da por hecho
package com.empresa.pedidos.dominio;

import java.math.BigDecimal;

public record LineaPedido(Long productoId, int cantidad, Money precio) {

    public Money subtotal() {
        return new Money(precio.importe().multiply(BigDecimal.valueOf(cantidad)), precio.moneda());
    }
}
