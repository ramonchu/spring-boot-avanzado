// Apartado 15.4.4: Wiring con Spring
package com.empresa.pedidos.infraestructura.adaptador.entrada;

import com.empresa.pedidos.dominio.puerto.entrada.ConfirmarPedidoUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final ConfirmarPedidoUseCase
        confirmarPedido;

    public PedidoController(
            ConfirmarPedidoUseCase uc) {
        this.confirmarPedido = uc;
    }

    @PostMapping("/{id}/confirmar")
    public ResponseEntity<Void> confirmar(
            @PathVariable Long id) {
        confirmarPedido.confirmar(id);
        return ResponseEntity
            .noContent().build();
    }
}
