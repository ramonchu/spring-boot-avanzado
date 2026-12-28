// Apartado 13.7.1: Compresión y cabeceras de caché
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.catalogo;

import java.util.concurrent.TimeUnit;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // --- Del libro, 13.7.1
    @GetMapping("/products/{id}")
    public ResponseEntity<Product> get(
        @PathVariable Long id) {
      Product p = service.findById(id);
      return ResponseEntity.ok()
          .cacheControl(CacheControl
              .maxAge(30, TimeUnit.MINUTES)
              .mustRevalidate())
          .eTag(String.valueOf(p.getVersion()))
          .body(p);
    }
    // --- Fin
}
