// Añadido: el texto lo da por hecho
package com.ejemplo.inventario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class InventarioApplication {

    record Stock(Long productoId, int cantidad, boolean conocido) {
    }

    public static void main(String[] args) {
        SpringApplication.run(InventarioApplication.class, args);
    }

    @GetMapping({"/api/stock/{id}", "/api/inventario/{id}"})
    Stock stock(@PathVariable Long id) {
        return new Stock(id, 10, true);
    }
}
