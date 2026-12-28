// Añadido: mensajeId es la clave de idempotencia del apartado 11.6.4.
package com.example.orders.event;

public record OrderEvent(Long orderId, String customer, double total, String mensajeId) {
}
