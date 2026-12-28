// Añadido: el texto lo da por hecho
package com.example.orders.idempotencia;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MensajesRepository extends JpaRepository<MensajeProcesado, Long> {

    boolean existsByMensajeId(String mensajeId);
}
