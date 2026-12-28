// Añadido: el texto lo da por hecho
package com.ejemplo.cabeceras;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class CabecerasApplication {

    public static void main(String[] args) {
        SpringApplication.run(CabecerasApplication.class, args);
    }

    @RestController
    static class Rutas {

        @GetMapping("/datos")
        String datos() {
            return "ok";
        }
    }
}
