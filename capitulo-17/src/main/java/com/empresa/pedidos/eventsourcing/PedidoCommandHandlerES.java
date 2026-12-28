// Apartado 17.5.1: Flujo completo de un comando
package com.empresa.pedidos.eventsourcing;

import com.empresa.pedidos.comandos.ConfirmarPedidoCommand;
import com.empresa.pedidos.dominio.DomainEvent;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class PedidoCommandHandlerES {

    private final EventStore store;
    private final ApplicationEventPublisher
        publisher;

    public void handle(
            ConfirmarPedidoCommand cmd) {
        // 1. Cargar historial de eventos
        List<DomainEvent> historial =
            store.cargar(
                cmd.pedidoId().toString());

        // 2. Reconstruir agregado
        PedidoEventSourced pedido =
            PedidoEventSourced
                .desde(historial);

        // 3. Versión esperada y lógica
        long versionEsperada =
            pedido.getVersion();
        List<DomainEvent> nuevos =
            pedido.confirmar();

        // 4. Guardar nuevos eventos
        store.guardar(
            cmd.pedidoId().toString(),
            "Pedido",
            versionEsperada,
            nuevos);

        // 5. Publicar para proyectores
        nuevos.forEach(
            publisher::publishEvent);
    }
}
