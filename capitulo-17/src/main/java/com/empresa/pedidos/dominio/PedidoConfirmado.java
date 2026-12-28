// Añadido: el texto lo da por hecho
package com.empresa.pedidos.dominio;

import java.time.LocalDateTime;

public record PedidoConfirmado(Long pedidoId, Money total, LocalDateTime timestamp)
        implements DomainEvent {
}
