// Apartado 10.7.3: Servir contenido estático desde Spring Boot
package com.ejemplo.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SpaController {
    @GetMapping("/{path:(?!api$|assets$|ws$"
        + "|actuator$|swagger-ui$|v3$)"
        + "[^.]*}/**")
    public String forward() {
        return "forward:/index.html";
    }
}
