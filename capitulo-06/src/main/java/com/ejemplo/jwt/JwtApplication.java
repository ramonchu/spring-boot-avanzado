// Añadido: el texto lo da por hecho
package com.ejemplo.jwt;

import java.util.List;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class JwtApplication {

    public static void main(String[] args) {
        new SpringApplicationBuilder(JwtApplication.class).profiles("jwt").run(args);
    }

    @RestController
    static class Rutas {

        @GetMapping("/autoridades")
        List<String> autoridades(Authentication auth) {
            return auth.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
        }
    }
}
