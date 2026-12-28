// Añadido: un controlador con el parámetro @CurrentUser UserInfo u, como el que describe el
//   texto.
package com.ejemplo.config;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioController {

    @GetMapping("/api/yo")
    UserInfo yo(@CurrentUser UserInfo u) {
        return u;
    }
}
