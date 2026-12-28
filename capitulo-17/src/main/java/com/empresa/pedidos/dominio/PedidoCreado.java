// Añadido: el texto lo da por hecho
package com.empresa.pedidos.dominio;

public record PedidoCreado(Long pedidoId, Long clienteId) implements DomainEvent {
}
