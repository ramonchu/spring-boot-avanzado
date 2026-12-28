// Apartado 9.4.1: Versionado por URI y por cabecera
// Añadido: lo que queda fuera de las marcas «Del libro»
// La misma ruta que ProductoController: decide la cabecera Accept.
package com.ejemplo.catalogo.versiones;

import com.ejemplo.catalogo.ProductoService;
import com.ejemplo.catalogo.ProductoV2Dto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
public class ProductoV2Controller {

    private final ProductoService servicio;

    public ProductoV2Controller(ProductoService servicio) {
        this.servicio = servicio;
    }

    // --- Del libro, 9.4.1
    @GetMapping(
        value = "/{id}",
        produces =
            "application/vnd.empresa.v2+json")
    public ProductoV2Dto obtenerV2(
            @PathVariable Long id) {
        return servicio.obtenerV2(id);
    }
    // --- Fin
}
