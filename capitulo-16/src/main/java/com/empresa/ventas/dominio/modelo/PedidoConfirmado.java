// Añadido: el texto lo da por hecho
package com.empresa.ventas.dominio.modelo;

public record PedidoConfirmado(PedidoId pedidoId, Money total) implements DomainEvent {
}
