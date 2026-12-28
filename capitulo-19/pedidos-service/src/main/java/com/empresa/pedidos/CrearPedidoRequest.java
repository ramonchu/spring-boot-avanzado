// Añadido: el texto lo da por hecho
package com.empresa.pedidos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CrearPedidoRequest(@NotNull Long clienteId, @NotNull Long productoId,
        @Positive int cantidad) {
}
