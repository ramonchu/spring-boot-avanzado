// Apartado 9.3.1: Pageable y Page en Spring Data
// Añadido: lo que queda fuera de las marcas «Del libro»
// En otra ruta, para convivir con el listado que restringe los campos (9.4.2).
package com.ejemplo.catalogo.paginacion;

import com.ejemplo.catalogo.ProductoDto;
import com.ejemplo.catalogo.ProductoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/listado/productos")
public class ListadoController {

    private final ProductoService servicio;

    public ListadoController(ProductoService servicio) {
        this.servicio = servicio;
    }

    // --- Del libro, 9.3.1
    @GetMapping
    public Page<ProductoDto> listar(
            Pageable pageable) {
        return servicio
            .listarPaginado(pageable);
    }
    // --- Fin
}
