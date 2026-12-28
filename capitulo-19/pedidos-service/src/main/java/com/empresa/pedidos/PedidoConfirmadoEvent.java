// Añadido: el texto lo da por hecho
package com.empresa.pedidos;

import java.math.BigDecimal;
import java.time.Instant;

public record PedidoConfirmadoEvent(Long pedidoId, BigDecimal total, Long clienteId,
        Instant momento) {
}
