// Añadido: el texto lo da por hecho
package com.ejemplo.catalogo;

import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication
public class CatalogoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CatalogoApplication.class, args);
    }

    // Abierta, para probar la API con curl. La de verdad, en com.ejemplo.seguridad (9.9.1)
    @Bean
    SecurityFilterChain abierta(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
            .csrf(csrf -> csrf.disable()).build();
    }

    @Bean
    CommandLineRunner datos(ProductoRepository repo) {
        return args -> repo.save(new Producto("Teclado", new BigDecimal("49.99")));
    }
}
