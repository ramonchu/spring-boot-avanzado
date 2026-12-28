// Apartado 9.5.2: RepresentationModelAssembler
package com.ejemplo.catalogo.hateoas;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import com.ejemplo.catalogo.ProductoDto;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

@Component
public class ProductoAssembler implements
    RepresentationModelAssembler<
        ProductoDto,
        EntityModel<ProductoDto>> {

    @Override
    public EntityModel<ProductoDto>
            toModel(ProductoDto dto) {
        return EntityModel.of(dto,
            linkTo(methodOn(
                ProductoController.class)
                .obtener(dto.id()))
                .withSelfRel());
    }
}
