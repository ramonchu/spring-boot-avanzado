// Apartado 17.3.1: Modelo de comandos
package com.empresa.pedidos.comandos;

import com.empresa.pedidos.dominio.PedidoCreado;
import com.empresa.pedidos.dominio.PedidoNoEncontrado;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class PedidoCommandHandler {

    private final PedidoRepository repo;
    private final ApplicationEventPublisher
        publisher;

    public void handle(
            ConfirmarPedidoCommand cmd) {
        Pedido pedido = repo
            .buscarPorId(cmd.pedidoId())
            .orElseThrow(() ->
                new PedidoNoEncontrado(
                    cmd.pedidoId()));

        pedido.confirmar();
        repo.guardar(pedido);
        pedido.pullEvents()
            .forEach(publisher::publishEvent);
    }

    public Long handle(
            CrearPedidoCommand cmd) {
        Pedido nuevo = Pedido.nuevo(
            cmd.clienteId());
        Pedido guardado =
            repo.guardar(nuevo);
        // El id lo asigna la base de datos:
        // el evento se crea tras guardar
        publisher.publishEvent(
            new PedidoCreado(
                guardado.getId(),
                cmd.clienteId()));
        return guardado.getId();
    }
}
