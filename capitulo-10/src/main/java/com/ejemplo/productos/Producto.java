// Añadido: el texto lo da por hecho
package com.ejemplo.productos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record Producto(@NotBlank String nombre, @Positive BigDecimal precio) {
}
