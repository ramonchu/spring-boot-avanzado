// Añadido: el texto lo da por hecho
package com.empresa.pedidos.api;

import jakarta.validation.constraints.NotNull;

public record CrearPedidoRequest(@NotNull Long clienteId) {
}
