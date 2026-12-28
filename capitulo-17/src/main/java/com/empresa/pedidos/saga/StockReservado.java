// Añadido: el texto lo da por hecho
package com.empresa.pedidos.saga;

import java.math.BigDecimal;

public record StockReservado(Long pedidoId, BigDecimal importe) {
}
