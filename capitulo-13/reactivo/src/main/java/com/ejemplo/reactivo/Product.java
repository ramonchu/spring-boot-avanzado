// Añadido: el texto lo da por hecho
package com.ejemplo.reactivo;

import java.math.BigDecimal;

public record Product(Long id, String name, BigDecimal price) {
}
