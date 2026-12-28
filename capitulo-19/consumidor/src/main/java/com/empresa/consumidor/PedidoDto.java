// Añadido: el texto lo da por hecho
package com.empresa.consumidor;

import java.math.BigDecimal;

public record PedidoDto(Long id, String estado, BigDecimal total, Long clienteId) {
}
