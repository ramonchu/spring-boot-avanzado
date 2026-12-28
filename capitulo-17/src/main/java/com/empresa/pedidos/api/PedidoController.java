// Apartado 17.6.1: Consistencia eventual en la práctica
package com.empresa.pedidos.api;

import com.empresa.pedidos.comandos.CrearPedidoCommand;
import com.empresa.pedidos.comandos.PedidoCommandHandler;
import com.empresa.pedidos.consultas.PedidoQueryHandler;
import jakarta.validation.Valid;
import java.net.URI;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoCommandHandler cmds;
    private final PedidoQueryHandler queries;

    @PostMapping
    public ResponseEntity<PedidoCreadoDto>
            crear(
            @Valid @RequestBody
            CrearPedidoRequest req) {
        // El comando devuelve el id creado
        Long id = cmds.handle(
            new CrearPedidoCommand(
                req.clienteId()));
        // Respondemos con los datos del
        // comando, sin ir al modelo de lectura
        URI location = URI.create(
            "/api/pedidos/" + id);
        return ResponseEntity
            .created(location)
            .body(new PedidoCreadoDto(id));
    }
}
