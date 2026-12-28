// Añadido: el texto lo da por hecho
package com.example.outbox;

public record OrderCreatedEvent(Long orderId, String customer) {
}
