// Añadido: el texto lo da por hecho
package com.ejemplo.ambito;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuditoriaController {

    // Singleton con un bean de ámbito request: lo que llega aquí es el proxy
    private final RequestAudit audit;

    public AuditoriaController(RequestAudit audit) {
        this.audit = audit;
    }

    @GetMapping("/auditoria")
    public List<String> auditoria(@RequestParam String evento) {
        audit.registrar(evento);
        return List.copyOf(audit.eventos());
    }
}
