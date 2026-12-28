// Apartado 1.2.1: La anotación @SpringBootApplication
package com.ejemplo.arranque;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(
            Application.class, args
        );
    }
}
