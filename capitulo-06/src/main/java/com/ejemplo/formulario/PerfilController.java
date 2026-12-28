// Apartado 6.1.2: SecurityContext y Authentication
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.formulario;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PerfilController {

    // --- Del libro, 6.1.2
    @GetMapping("/perfil")
    public String perfil() {
        Authentication auth =
            SecurityContextHolder.getContext()
                .getAuthentication();
        return "Usuario: " + auth.getName()
            + ", roles: " + auth.getAuthorities();
    }
    // --- Fin
}
