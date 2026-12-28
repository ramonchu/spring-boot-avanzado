// Apartado 11.2.1: Publicación y escucha de eventos
package com.example.orders;

public record OrderCreatedEvent(
    Long orderId, String customer) {}
