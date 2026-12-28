// Añadido: el texto lo da por hecho
package com.empresa.pedidos.consultas;

import java.time.LocalDateTime;

public interface PedidoDetalleDto extends PedidoResumenDto {

    String getClienteNombre();

    int getNumLineas();

    LocalDateTime getFechaConfirmacion();
}
