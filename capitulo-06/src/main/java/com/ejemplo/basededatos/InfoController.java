// Añadido: el texto lo da por hecho
package com.ejemplo.basededatos;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @GetMapping({"/info", "/api/datos", "/admin/panel"})
    String ok() {
        return "ok";
    }
}
