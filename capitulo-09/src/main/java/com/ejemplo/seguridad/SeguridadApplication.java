// Añadido: el texto lo da por hecho
package com.ejemplo.seguridad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class SeguridadApplication {

    public static void main(String[] args) {
        SpringApplication.run(SeguridadApplication.class, args);
    }

    @RestController
    static class Rutas {

        @GetMapping({"/api/public/hola", "/api/privado"})
        String hola() {
            return "hola";
        }
    }
}
