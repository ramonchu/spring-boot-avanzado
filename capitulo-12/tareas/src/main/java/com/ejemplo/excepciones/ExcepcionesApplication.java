// Añadido: el texto lo da por hecho
package com.ejemplo.excepciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class ExcepcionesApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExcepcionesApplication.class, args);
    }

    @Component
    static class Avisos {

        @Async
        void enviar() {
            throw new IllegalStateException("sin conexión");
        }
    }
}
