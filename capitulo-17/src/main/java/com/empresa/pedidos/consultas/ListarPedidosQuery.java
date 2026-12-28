// Apartado 17.2.2: Modelos independientes
package com.empresa.pedidos.consultas;

import java.time.LocalDateTime;
import org.springframework.data.domain.Pageable;

// Query: intención de consultar datos
public record ListarPedidosQuery(
    String estado,
    LocalDateTime desde,
    LocalDateTime hasta,
    Pageable pageable) {}
