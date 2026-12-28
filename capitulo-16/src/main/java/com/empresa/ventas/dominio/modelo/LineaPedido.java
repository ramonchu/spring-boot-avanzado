// Añadido: el texto lo da por hecho
package com.empresa.ventas.dominio.modelo;

import java.math.BigDecimal;

public record LineaPedido(ProductoId productoId, int cantidad, Money precioUnitario) {

    public Money subtotal() {
        return new Money(precioUnitario.getImporte().multiply(BigDecimal.valueOf(cantidad)),
            precioUnitario.getMoneda());
    }
}
