// Apartado 17.6.3: Estrategias de snapshot
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.empresa.pedidos.eventsourcing;

import com.empresa.pedidos.dominio.DomainEvent;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PedidoCargador {

    private final SnapshotService snapshots;
    private final EventStore store;

    // --- Del libro, 17.6.3
    public PedidoEventSourced cargar(
            String pedidoId) {
        Optional<Snapshot> snap =
            snapshots.cargar(pedidoId);

        long desdeVersion = snap
            .map(Snapshot::getVersion)
            .orElse(-1L);

        List<DomainEvent> historial =
            store.cargarDesdeVersion(
                pedidoId, desdeVersion + 1);

        if (snap.isPresent()) {
            PedidoEventSourced pedido =
                snapshots.restaurar(
                    snap.get());
            historial.forEach(pedido::apply);
            return pedido;
        }
        return PedidoEventSourced
            .desde(historial);
    }
    // --- Fin
}
