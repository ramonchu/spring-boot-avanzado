// Apartado 9.4.2: Estrategia de deprecación
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.catalogo.versiones;

import com.ejemplo.catalogo.ProductoService;
import com.ejemplo.catalogo.ProductoV1Dto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoV1Controller {

    private final ProductoService servicio;

    public ProductoV1Controller(ProductoService servicio) {
        this.servicio = servicio;
    }

    // --- Del libro, 9.4.2
    @GetMapping("/{id}")
    public ResponseEntity<ProductoV1Dto>
            obtener(@PathVariable Long id) {
        return ResponseEntity
            .ok()
            .header("Deprecation",
                "@1798761600")
            .header("Sunset",
                "Thu, 01 Jul 2027 00:00:00 GMT")
            .body(servicio.obtenerV1(id));
    }
    // --- Fin
}
