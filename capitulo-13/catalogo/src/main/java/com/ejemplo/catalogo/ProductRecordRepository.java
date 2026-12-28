// Apartado 13.5.2: Proyecciones y consultas nativas
// Añadido: lo que queda fuera de las marcas «Del libro»
// Otro repositorio, porque el método se llama igual que en ProductRepository.
package com.ejemplo.catalogo;

import java.util.List;

public interface ProductRecordRepository extends org.springframework.data.repository.Repository<Product, Long> {

    // --- Del libro, 13.5.2
    // Spring Data resuelve el constructor
    // automáticamente si los nombres coinciden
    List<ProductSummaryRecord>
        findByCategory(String c);
    // --- Fin
}
