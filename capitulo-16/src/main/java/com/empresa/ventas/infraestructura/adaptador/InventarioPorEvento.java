// Añadido: traduce el pedido al evento de integración que escucha el módulo inventario
//   (16.7.2).
package com.empresa.ventas.infraestructura.adaptador;

import com.empresa.integracion.PedidoConfirmadoEvent;
import com.empresa.ventas.aplicacion.InventarioService;
import com.empresa.ventas.dominio.modelo.PedidoId;
import com.empresa.ventas.dominio.puerto.salida.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventarioPorEvento implements InventarioService {

    private final PedidoRepository pedidos;
    private final ApplicationEventPublisher publisher;

    @Override
    public void reservar(PedidoId pedidoId) {
        var pedido = pedidos.buscarPorId(pedidoId).orElseThrow();
        publisher.publishEvent(new PedidoConfirmadoEvent(pedidoId.valor(),
            pedido.getLineas().stream().map(l -> new PedidoConfirmadoEvent.Linea(
                l.productoId().valor(), l.cantidad())).toList()));
    }
}
