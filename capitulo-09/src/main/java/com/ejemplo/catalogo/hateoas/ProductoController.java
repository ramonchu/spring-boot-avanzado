// Apartado 9.5.1: Spring HATEOAS y EntityModel
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.catalogo.hateoas;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import com.ejemplo.catalogo.ProductoDto;
import com.ejemplo.catalogo.ProductoService;
import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("productoHateoasController")
@RequestMapping("/api/hateoas/productos")
public class ProductoController {

    private final ProductoService servicio;
    private final ProductoAssembler assembler;

    public ProductoController(ProductoService servicio, ProductoAssembler assembler) {
        this.servicio = servicio;
        this.assembler = assembler;
    }

    // --- Del libro, 9.5.1
    @GetMapping("/{id}")
    public EntityModel<ProductoDto> obtener(
            @PathVariable Long id) {
        ProductoDto dto =
            servicio.buscarPorId(id);
        return EntityModel.of(dto,
            linkTo(methodOn(
                ProductoController.class)
                .obtener(id)).withSelfRel());
    }
    // --- Fin

    // El mismo enlace, con el assembler del apartado 9.5.2
    @GetMapping
    public CollectionModel<EntityModel<ProductoDto>> listar(Pageable pageable) {
        return assembler.toCollectionModel(servicio.listarPaginado(pageable));
    }
}
