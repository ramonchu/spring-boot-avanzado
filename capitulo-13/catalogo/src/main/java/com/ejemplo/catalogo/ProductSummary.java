// Apartado 13.5.2: Proyecciones y consultas nativas
package com.ejemplo.catalogo;

import java.math.BigDecimal;

public interface ProductSummary {
  Long getId();
  String getName();
  BigDecimal getPrice();
}
