// Apartado 4.6: Optimistic locking con @Version
// Apartado 4.9: Paginación: Page frente a Slice
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoService {

    private final ProductoRepository repo;
    private final ProductoRepository productoRepo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
        this.productoRepo = repo;
    }

    // --- Del libro, 4.6
    // Manejo de la excepción en el servicio
    @Transactional
    public Producto actualizarPrecio(
            Long id, BigDecimal nuevoPrecio) {
        try {
            Producto p = repo.findById(id)
                .orElseThrow();
            p.setPrecio(nuevoPrecio);
            return repo.saveAndFlush(p);
        } catch (ObjectOptimisticLockingFailureException e) {
            throw new ConflictoActualizacionException(
                "El producto fue modificado " +
                "por otro usuario. " +
                "Por favor, recarga y reintenta."
            );
        }
    }
    // --- Fin

    public boolean hayMasElectronica() {
        // --- Del libro, 4.9
        // Uso en el servicio
        Slice<Producto> slice = productoRepo
            .findByCategoria("electronica",
                PageRequest.of(0, 20));
        boolean hayMas = slice.hasNext();
        List<Producto> productos =
            slice.getContent();
        // --- Fin
        return hayMas;
    }
}
