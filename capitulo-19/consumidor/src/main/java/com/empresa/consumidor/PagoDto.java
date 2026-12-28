// Añadido: el texto lo da por hecho
package com.empresa.consumidor;

import java.math.BigDecimal;

public record PagoDto(String id, Long pedidoId, BigDecimal importe) {
}
