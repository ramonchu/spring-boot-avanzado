// Añadido: el texto lo da por hecho
package com.ejemplo.pedido;

import jakarta.validation.constraints.NotBlank;

public record CrearPedidoRequest(@NotBlank String clienteId) {
}
