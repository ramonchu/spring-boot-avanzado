// Añadido: el texto lo da por hecho
package com.example.outbox;

import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OutboxRepository extends JpaRepository<OutboxMessage, Long> {

    List<OutboxMessage> findByPublishedFalseOrderById(Pageable pagina);
}
