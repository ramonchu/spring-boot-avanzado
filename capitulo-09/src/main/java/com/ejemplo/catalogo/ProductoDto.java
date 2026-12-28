// Añadido: el texto lo da por hecho
package com.ejemplo.catalogo;

import java.math.BigDecimal;

public record ProductoDto(Long id, String nombre, BigDecimal precio, long version) {
}
