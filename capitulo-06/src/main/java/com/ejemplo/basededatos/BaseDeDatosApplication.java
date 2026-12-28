// Añadido: el texto lo da por hecho
package com.ejemplo.basededatos;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BaseDeDatosApplication {

    public static void main(String[] args) {
        SpringApplication.run(BaseDeDatosApplication.class, args);
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Usuarios de prueba: ana/clave (USER) y admin/clave (ADMIN)
    @Bean
    CommandLineRunner usuarios(UsuarioRepository repo, PasswordEncoder enc) {
        return args -> {
            repo.save(new Usuario("ana", enc.encode("clave"), "ROLE_USER"));
            repo.save(new Usuario("admin", enc.encode("clave"), "ROLE_ADMIN"));
        };
    }
}
