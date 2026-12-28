// Apartado 17.4.4: Event Store con Spring Data
package com.empresa.pedidos.eventsourcing;

import com.empresa.pedidos.dominio.DomainEvent;
import com.empresa.pedidos.dominio.LineaAgregada;
import com.empresa.pedidos.dominio.PedidoConfirmado;
import com.empresa.pedidos.dominio.PedidoCreado;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventStore {

    private final EventoStoreRepository repo;
    private final ObjectMapper json;

    public void guardar(String agregadoId,
                        String tipo,
                        long versionEsperada,
                        List<DomainEvent> evs) {
        long version = repo
            .findMaxVersion(agregadoId)
            .orElse(-1L);
        if (version != versionEsperada) {
            throw new ConcurrencyException(
                agregadoId, version,
                versionEsperada);
        }
        long siguiente = version + 1;
        for (DomainEvent ev : evs) {
            EventoStoreEntry entry =
                new EventoStoreEntry();
            entry.setAgregadoId(agregadoId);
            entry.setAgregadoTipo(tipo);
            entry.setEventoTipo(
                ev.getClass().getSimpleName());
            entry.setVersion(siguiente++);
            entry.setPayload(serializar(ev));
            entry.setOcurridoEn(
                LocalDateTime.now());
            repo.save(entry);
        }
    }

    private String serializar(
            DomainEvent ev) {
        try {
            return json.writeValueAsString(ev);
        } catch (JsonProcessingException e) {
            throw new SerializacionException(e);
        }
    }

    // Añadido: la lectura, que usan los apartados 17.4.5 y 17.6.3
    private static final Map<String, Class<? extends DomainEvent>> TIPOS = Map.of(
        "PedidoCreado", PedidoCreado.class,
        "LineaAgregada", LineaAgregada.class,
        "PedidoConfirmado", PedidoConfirmado.class);

    public List<DomainEvent> cargar(String agregadoId) {
        return repo.findByAgregadoIdOrderByVersionAsc(agregadoId).stream()
            .map(this::deserializar).toList();
    }

    public List<DomainEvent> cargarDesdeVersion(String agregadoId, long version) {
        return repo.findByAgregadoIdAndVersionGreaterThanEqualOrderByVersionAsc(agregadoId, version)
            .stream().map(this::deserializar).toList();
    }

    private DomainEvent deserializar(EventoStoreEntry entry) {
        try {
            return json.readValue(entry.getPayload(), TIPOS.get(entry.getEventoTipo()));
        } catch (JsonProcessingException e) {
            throw new SerializacionException(e);
        }
    }
}
