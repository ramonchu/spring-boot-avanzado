// Añadido: el texto lo da por hecho
package com.ejemplo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping("/api/pedidos")
    @ResponseStatus(HttpStatus.CREATED)
    PedidoDto crear(@RequestBody PedidoDto dto) {
        return new PedidoDto(service.crear(dto.clienteId()).getClienteId());
    }
}
