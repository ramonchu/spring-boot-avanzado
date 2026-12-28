// Añadido: el texto lo da por hecho
package com.ejemplo.sesiones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class SesionesApplication {

    public static void main(String[] args) {
        SpringApplication.run(SesionesApplication.class, args);
    }

    @RestController
    static class Rutas {

        @GetMapping({"/api/datos", "/datos"})
        String datos() {
            return "ok";
        }
    }
}
