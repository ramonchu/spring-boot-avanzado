// Apartado 13.4.3: Invalidación basada en eventos
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.eventos;

import com.ejemplo.catalogo.Product;
import com.ejemplo.catalogo.ProductRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class ProductWriter {

    private final ProductRepository repo;
    private final ApplicationEventPublisher publisher;

    public ProductWriter(ProductRepository repo, ApplicationEventPublisher publisher) {
        this.repo = repo;
        this.publisher = publisher;
    }

    // --- Del libro, 13.4.3
    @CacheEvict(value="products", key="#p.id")
    public Product save(Product p) {
      Product saved = repo.save(p);
      publisher.publishEvent(
          new CacheInvalidEvent(
              "products", saved.getId()));
      return saved;
    }
    // --- Fin
}
