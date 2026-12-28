// Apartado 17.2.2: Modelos independientes
package com.empresa.pedidos.comandos;

// Command: intención de modificar estado
public record ConfirmarPedidoCommand(
    Long pedidoId,
    String operadorId) {}
