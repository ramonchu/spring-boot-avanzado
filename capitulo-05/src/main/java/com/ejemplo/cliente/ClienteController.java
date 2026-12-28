// Apartado 5.5.1: Bean Validation con @Valid
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.cliente;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClienteController {

    private final ClienteService svc;

    ClienteController(ClienteService svc) {
        this.svc = svc;
    }

    // --- Del libro, 5.5.1
    @PostMapping("/api/clientes")
    ResponseEntity<Cliente> crear(
            @Valid @RequestBody
            CrearClienteRequest dto) {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(svc.crear(dto));
    }
    // --- Fin
}
