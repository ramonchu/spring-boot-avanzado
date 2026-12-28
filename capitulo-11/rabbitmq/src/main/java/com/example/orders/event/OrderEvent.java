// Añadido: el texto lo da por hecho
package com.example.orders.event;

public record OrderEvent(Long orderId, String customer, double total) {
}
