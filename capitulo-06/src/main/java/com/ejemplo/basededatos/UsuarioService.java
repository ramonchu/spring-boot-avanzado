// Apartado 6.3.2: Autenticación con base de datos
package com.ejemplo.basededatos;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// @RequiredArgsConstructor es de Lombok:
// genera el constructor con los campos final.
// Requiere la dependencia org.projectlombok:lombok
// y activar el procesamiento de anotaciones (IDE/build).
@Service @RequiredArgsConstructor
public class UsuarioService
        implements UserDetailsService {
    private final UsuarioRepository repo;

    @Override
    public UserDetails loadUserByUsername(
            String username) {
        return repo.findByUsername(username)
            .orElseThrow(() ->
                new UsernameNotFoundException(
                    "No encontrado: " + username
            ));
    }
}
