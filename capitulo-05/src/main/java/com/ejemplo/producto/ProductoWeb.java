// Apartado 5.2.1: @RestController vs @Controller
package com.ejemplo.producto;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller // devuelve nombre de vista
public class ProductoWeb {
    @GetMapping("/productos/{id}")
    String detalle(@PathVariable Long id,
            Model model) {
        model.addAttribute("p",
            svc.buscar(id));
        return "productos/detalle";
    }

    // Añadido
    private final ProductoService svc;

    ProductoWeb(ProductoService svc) {
        this.svc = svc;
    }
}
