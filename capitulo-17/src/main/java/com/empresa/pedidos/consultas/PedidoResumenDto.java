// Añadido: el texto lo da por hecho
package com.empresa.pedidos.consultas;

import java.math.BigDecimal;

public interface PedidoResumenDto {

    Long getId();

    String getEstado();

    BigDecimal getTotal();
}
