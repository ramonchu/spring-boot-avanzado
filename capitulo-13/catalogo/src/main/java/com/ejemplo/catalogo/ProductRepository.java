// Apartado 13.5.2: Proyecciones y consultas nativas
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.catalogo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // --- Del libro, 13.5.2
    List<ProductSummary> findByCategory(String c);
    @Query(value = """
        SELECT category, COUNT(*) cnt,
               AVG(price) avg
        FROM products GROUP BY category""",
        nativeQuery = true)
    List<Object[]> getCategoryStats();
    // --- Fin
}
