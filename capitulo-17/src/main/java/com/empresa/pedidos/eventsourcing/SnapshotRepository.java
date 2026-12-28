// Añadido: el texto lo da por hecho
package com.empresa.pedidos.eventsourcing;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SnapshotRepository extends JpaRepository<Snapshot, Long> {

    Optional<Snapshot> findTopByAgregadoIdOrderByVersionDesc(String agregadoId);
}
