// Añadido: el texto lo da por hecho
package com.ejemplo.pedidos;

public record PagoRequest(Long pedidoId, double importe) {
}
