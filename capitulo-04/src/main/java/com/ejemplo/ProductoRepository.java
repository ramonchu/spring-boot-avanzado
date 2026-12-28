// Apartado 4.9: Paginación: Page frente a Slice
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // --- Del libro, 4.9
    // Devuelve Slice sin consulta de conteo
    Slice<Producto> findByCategoria(
        String categoria, Pageable pageable);
    // --- Fin
}
