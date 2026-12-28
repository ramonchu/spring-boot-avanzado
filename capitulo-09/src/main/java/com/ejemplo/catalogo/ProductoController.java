// Apartado 9.2.1: @RestController y @RequestMapping
// Apartado 9.2.2: ResponseEntity y control de respuestas
// Apartado 9.3.2: Ordenación dinámica
package com.ejemplo.catalogo;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService servicio;

    public ProductoController(
            ProductoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/{id}")
    public ProductoDto obtener(
            @PathVariable Long id) {
        return servicio.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<ProductoDto> crear(
            @Valid @RequestBody
            ProductoCrearDto dto) {
        ProductoDto creado =
            servicio.crear(dto);
        URI uri = URI.create(
            "/api/productos/"
            + creado.id());
        return ResponseEntity
            .created(uri).body(creado);
    }

    // --- Del libro, 9.2.2
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity
            .noContent().build();
    }
    // --- Fin

    // --- Del libro, 9.3.2
    private static final Set<String> CAMPOS =
        Set.of("nombre", "precio", "fecha");

    @GetMapping
    public Page<ProductoDto> listar(
            Pageable pageable) {
        pageable.getSort().forEach(o -> {
            if (!CAMPOS.contains(
                    o.getProperty())) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Campo no ordenable: "
                    + o.getProperty());
            }
        });
        return servicio
            .listarPaginado(pageable);
    }
    // --- Fin
}
