// Apartado 4.7.2: Proyecciones con clase DTO
package com.ejemplo;

import java.math.BigDecimal;

public record PedidoResumen(
    Long id, String clienteNombre,
    BigDecimal total) {}
