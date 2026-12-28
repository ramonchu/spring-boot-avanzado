// Añadido: el texto lo da por hecho
package com.ejemplo.catalogo;

import java.math.BigDecimal;

public record ProductoV2Dto(Long id, String nombre, BigDecimal precio, String moneda) {
}
