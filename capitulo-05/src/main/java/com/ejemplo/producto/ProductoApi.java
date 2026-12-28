// Apartado 5.2.1: @RestController vs @Controller
package com.ejemplo.producto;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // = @Controller+@ResponseBody
@RequestMapping("/api/productos")
public class ProductoApi {
    @GetMapping("/{id}")
    Producto obtener(
            @PathVariable Long id) {
        return svc.buscar(id);
    }

    // Añadido
    private final ProductoService svc;

    ProductoApi(ProductoService svc) {
        this.svc = svc;
    }

    // Añadido: para probar el manejador de excepciones de seguridad
    @DeleteMapping("/{id}")
    void borrar(@PathVariable Long id) {
        svc.borrar(id);
    }
}
