// Apartado 16.6.1: Publicación con ApplicationEventPublisher
package com.empresa.ventas.aplicacion;

import com.empresa.ventas.dominio.modelo.Pedido;
import com.empresa.ventas.dominio.modelo.PedidoId;
import com.empresa.ventas.dominio.modelo.PedidoNoEncontrado;
import com.empresa.ventas.dominio.puerto.salida.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class PedidoApplicationService {

    private final PedidoRepository repo;
    private final ApplicationEventPublisher
        publisher;

    public void confirmarPedido(
            PedidoId pedidoId) {
        Pedido pedido = repo
            .buscarPorId(pedidoId)
            .orElseThrow(() ->
                new PedidoNoEncontrado(
                    pedidoId));

        pedido.confirmar();
        repo.guardar(pedido);

        // Los eventos se publican DESPUÉS
        // de guardar: si algo falla
        // antes, no se emite ninguno
        pedido.pullEvents()
            .forEach(publisher::publishEvent);
    }
}
