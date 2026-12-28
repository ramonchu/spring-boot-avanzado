// Añadido: el texto lo da por hecho
package com.ejemplo.pago;

public record PagoRequest(String clienteId, double importe) {
}
