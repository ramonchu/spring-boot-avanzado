// Apartado 17.4.4: Event Store con Spring Data
package com.empresa.pedidos.eventsourcing;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EventoStoreRepository
        extends JpaRepository<
            EventoStoreEntry, Long> {

    List<EventoStoreEntry>
    findByAgregadoIdOrderByVersionAsc(
        String agregadoId);

    @Query("""
        SELECT MAX(e.version)
        FROM EventoStoreEntry e
        WHERE e.agregadoId = :id
        """)
    Optional<Long>
    findMaxVersion(
        @Param("id") String id);

    // Añadido: para EventStore.cargarDesdeVersion()
    List<EventoStoreEntry> findByAgregadoIdAndVersionGreaterThanEqualOrderByVersionAsc(
        String agregadoId, Long version);
}
