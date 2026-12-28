// Añadido: el texto lo da por hecho
package com.ejemplo.producto;

import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    public Optional<Producto> buscar(Long id) {
        return repo.findById(id);
    }
}
