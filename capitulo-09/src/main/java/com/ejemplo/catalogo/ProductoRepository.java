// Añadido: el texto lo da por hecho
package com.ejemplo.catalogo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
