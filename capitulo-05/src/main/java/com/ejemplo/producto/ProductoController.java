// Apartado 5.4: CORS a nivel de controlador
package com.ejemplo.producto;

import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(
    origins = "https://app.miempresa.com",
    methods = {RequestMethod.GET,
               RequestMethod.POST},
    allowedHeaders = {"Content-Type",
                      "Authorization"},
    maxAge = 3600)
public class ProductoController {
    // métodos del controlador

    // Añadido
    @GetMapping
    List<String> listar() {
        return List.of("Teclado");
    }
}
