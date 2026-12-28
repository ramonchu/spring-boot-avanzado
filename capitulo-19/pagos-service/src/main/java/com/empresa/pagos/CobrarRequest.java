// Añadido: el texto lo da por hecho
package com.empresa.pagos;

import java.math.BigDecimal;

public record CobrarRequest(Long pedidoId, BigDecimal importe) {
}
