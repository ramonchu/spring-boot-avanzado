// Apartado 9.6.2: Anotaciones de documentación
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.catalogo.documentacion;

import com.ejemplo.catalogo.ProductoDto;
import com.ejemplo.catalogo.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/documentado/productos")
public class ProductoDocumentadoController {

    private final ProductoService servicio;

    public ProductoDocumentadoController(ProductoService servicio) {
        this.servicio = servicio;
    }

    // --- Del libro, 9.6.2
    @Operation(summary = "Obtener producto")
    @ApiResponse(responseCode = "200",
        description = "Producto encontrado")
    @ApiResponse(responseCode = "404",
        description = "No existe")
    @GetMapping("/{id}")
    public ProductoDto obtener(
            @PathVariable Long id) {
        return servicio.buscarPorId(id);
    }
    // --- Fin

    // Para que el DTO con @Schema salga en la especificación
    @PostMapping
    public ProductoDto crear(@Valid @RequestBody
            com.ejemplo.catalogo.documentacion.ProductoCrearDto dto) {
        return servicio.crear(
            new com.ejemplo.catalogo.ProductoCrearDto(dto.nombre(), dto.precio()));
    }
}
