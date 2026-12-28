// Añadido: el texto lo da por hecho
package com.ejemplo.producto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Producto(Long id, String nombre, BigDecimal precioBase, LocalDate fechaAlta) {
}
