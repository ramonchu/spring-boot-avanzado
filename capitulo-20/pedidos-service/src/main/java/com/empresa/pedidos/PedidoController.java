// Añadido: el texto lo da por hecho
package com.empresa.pedidos;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final com.empresa.pedidos.trazas.PedidoService consultas;
    private final com.empresa.pedidos.logs.PedidoService confirmaciones;
    private final PedidoMetrics metricas;

    @GetMapping("/{id}")
    PedidoDto obtener(@PathVariable Long id) {
        return consultas.obtener(id);
    }

    @PostMapping("/{id}/confirmar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void confirmar(@PathVariable Long id) {
        metricas.confirmar(() -> confirmaciones.confirmar(id));
    }
}
