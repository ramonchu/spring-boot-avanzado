// Añadido: el texto lo da por hecho
package com.empresa.pedidos.dominio;

public record LineaAgregada(Long pedidoId, Long productoId, int cantidad, Money precio)
        implements DomainEvent {
}
