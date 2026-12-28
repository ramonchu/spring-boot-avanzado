// Apartado 17.6.3: Estrategias de snapshot
package com.empresa.pedidos.eventsourcing;

import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class SnapshotService {

    private final SnapshotRepository snapRepo;
    private final ObjectMapper json;

    private static final int
        EVENTOS_POR_SNAPSHOT = 50;

    public SnapshotService(
            SnapshotRepository snapRepo,
            ObjectMapper json) {
        this.snapRepo = snapRepo;
        // El agregado no expone su estado:
        // se guardan y se leen los campos
        this.json = json.copy()
            .setVisibility(
                PropertyAccessor.FIELD,
                Visibility.ANY);
    }

    public Optional<Snapshot> cargar(
            String agregadoId) {
        return snapRepo
            .findTopByAgregadoIdOrderByVersionDesc(
                agregadoId);
    }

    public void crearSiNecesario(
            String agregadoId,
            Object estado,
            long version) {
        long ultima = cargar(agregadoId)
            .map(Snapshot::getVersion)
            .orElse(-1L);
        if (version - ultima
                >= EVENTOS_POR_SNAPSHOT) {
            Snapshot snap = new Snapshot();
            snap.setAgregadoId(agregadoId);
            snap.setVersion(version);
            snap.setEstado(
                serializar(estado));
            snapRepo.save(snap);
        }
    }

    private String serializar(Object estado) {
        try {
            return json
                .writeValueAsString(estado);
        } catch (JsonProcessingException e) {
            throw new SerializacionException(e);
        }
    }

    public PedidoEventSourced restaurar(
            Snapshot snap) {
        try {
            return json.readValue(
                snap.getEstado(),
                PedidoEventSourced.class);
        } catch (JsonProcessingException e) {
            throw new SerializacionException(e);
        }
    }
}
