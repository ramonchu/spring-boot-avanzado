// Añadido: el texto lo da por hecho
package com.ejemplo.producto;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByPrecioLessThan(double precio);
}
