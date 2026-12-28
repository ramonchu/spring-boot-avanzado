// Añadido: el texto lo da por hecho
package com.ejemplo.producto;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping("/api/productos/{id}")
    ResponseEntity<Producto> obtener(@PathVariable Long id) {
        return ResponseEntity.of(service.buscar(id));
    }
}
