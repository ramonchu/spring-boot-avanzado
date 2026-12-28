// Añadido: el texto lo da por hecho
package com.ejemplo.catalogo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    public ProductoDto buscarPorId(Long id) {
        return repo.findById(id).map(ProductoService::dto).orElseThrow(() ->
            new RecursoNoEncontradoException("El producto con id " + id + " no existe"));
    }

    public ProductoDto crear(ProductoCrearDto dto) {
        return dto(repo.save(new Producto(dto.nombre(), dto.precio())));
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    public Page<ProductoDto> listarPaginado(Pageable pageable) {
        return repo.findAll(pageable).map(ProductoService::dto);
    }

    public ProductoV1Dto obtenerV1(Long id) {
        return new ProductoV1Dto(id, buscarPorId(id).nombre());
    }

    public ProductoV2Dto obtenerV2(Long id) {
        var p = buscarPorId(id);
        return new ProductoV2Dto(id, p.nombre(), p.precio(), "EUR");
    }

    private static ProductoDto dto(Producto p) {
        return new ProductoDto(p.getId(), p.getNombre(), p.getPrecio(), p.getVersion());
    }
}
