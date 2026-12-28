// Añadido: el texto lo da por hecho
package com.ejemplo.catalogo;

import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableCaching
public class CatalogoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CatalogoApplication.class, args);
    }

    @Bean
    CommandLineRunner datos(ProductRepository repo) {
        return args -> {
            repo.save(new Product("Teclado", "informática", new BigDecimal("50.00")));
            repo.save(new Product("Ratón", "informática", new BigDecimal("30.00")));
            repo.save(new Product("Silla", "muebles", new BigDecimal("200.00")));
        };
    }
}
