// Apartado 5.2.2: @RequestMapping y variantes
package com.ejemplo.pedido;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    @GetMapping
    List<Pedido> listar(
          @RequestParam(
            defaultValue = "0") int pg) {
        return svc.listar(pg);
    }
    @PostMapping
    ResponseEntity<Pedido> crear(
          @Valid @RequestBody
          CrearPedidoRequest dto) {
        var p = svc.crear(dto);
        return ResponseEntity.created(
          URI.create("/api/pedidos/"
            + p.getId())).body(p);
    }

    // Añadido
    private final PedidoService svc;

    PedidoController(PedidoService svc) {
        this.svc = svc;
    }
}
