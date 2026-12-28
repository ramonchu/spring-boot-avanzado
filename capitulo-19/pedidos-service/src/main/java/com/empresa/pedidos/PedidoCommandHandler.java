// Añadido: el texto lo da por hecho
package com.empresa.pedidos;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoCommandHandler {

    private final PedidoRepository repo;

    public Long handle(CrearPedidoCommand cmd) {
        var d = cmd.datos();
        return repo.guardar(new Pedido(d.clienteId(), d.productoId(), d.cantidad())).getId();
    }
}
