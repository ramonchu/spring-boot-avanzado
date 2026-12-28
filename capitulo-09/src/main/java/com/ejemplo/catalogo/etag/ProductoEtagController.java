// Apartado 9.1.7: ETags y caché HTTP: control de versiones de recursos
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.catalogo.etag;

import com.ejemplo.catalogo.ProductoDto;
import com.ejemplo.catalogo.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/etag/productos")
public class ProductoEtagController {

    private final ProductoService servicio;

    public ProductoEtagController(ProductoService servicio) {
        this.servicio = servicio;
    }

    // --- Del libro, 9.1.7
    @GetMapping("/{id}")
    public ResponseEntity<ProductoDto> obtenerConEtag(
            @PathVariable Long id,
            @RequestHeader(
                value = "If-None-Match",
                required = false) String ifNoneMatch) {
        ProductoDto dto = servicio.buscarPorId(id);
        String etag = "\"v" + dto.version() + "\"";
        if (etag.equals(ifNoneMatch)) {
            return ResponseEntity
                .status(HttpStatus.NOT_MODIFIED)
                .eTag(etag).build();
        }
        return ResponseEntity.ok()
            .eTag(etag)
            .body(dto);
    }
    // --- Fin
}
