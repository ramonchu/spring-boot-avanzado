// Añadido: el texto lo da por hecho
package com.ejemplo.producto;

import jakarta.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    public Producto buscar(Long id) {
        if (id != 1) {
            throw new EntityNotFoundException("No existe el producto " + id);
        }
        return new Producto(1L, "Teclado", new BigDecimal("49.99"), LocalDate.of(2026, 1, 15));
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void borrar(Long id) {
    }
}
