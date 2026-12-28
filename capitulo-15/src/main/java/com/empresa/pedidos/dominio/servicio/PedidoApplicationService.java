// Apartado 15.3.2: Adaptadores primarios y secundarios
package com.empresa.pedidos.dominio.servicio;

import com.empresa.pedidos.dominio.modelo.Pedido;
import com.empresa.pedidos.dominio.modelo.PedidoNoEncontrado;
import com.empresa.pedidos.dominio.puerto.entrada.ConfirmarPedidoUseCase;
import com.empresa.pedidos.dominio.puerto.salida.NotificacionService;
import com.empresa.pedidos.dominio.puerto.salida.PedidoRepository;

// Servicio de dominio: implementa
// el puerto de entrada
public class PedidoApplicationService
        implements ConfirmarPedidoUseCase {

    private final PedidoRepository repo;
    private final NotificacionService notif;

    public PedidoApplicationService(
            PedidoRepository repo,
            NotificacionService notif) {
        this.repo = repo;
        this.notif = notif;
    }

    @Override
    public void confirmar(Long pedidoId) {
        Pedido pedido = repo
            .buscarPorId(pedidoId)
            .orElseThrow(() ->
                new PedidoNoEncontrado(
                    pedidoId));
        pedido.confirmar();
        repo.guardar(pedido);
        notif.notificarConfirmacion(pedido);
    }
}
