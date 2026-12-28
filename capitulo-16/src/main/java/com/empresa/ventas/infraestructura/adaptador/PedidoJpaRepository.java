// Apartado 16.5.2: Implementación con Spring Data JPA
package com.empresa.ventas.infraestructura.adaptador;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

// Repositorio JPA: detalle de
// infraestructura, no del dominio
interface PedidoJpaRepository
        extends JpaRepository<PedidoEntity,
            Long> {

    List<PedidoEntity> findByEstado(
        String estado);

    @Query("""
        SELECT p FROM PedidoEntity p
        WHERE p.clienteId = :clienteId
        AND p.fechaCreacion >= :desde
        ORDER BY p.fechaCreacion DESC
        """)
    List<PedidoEntity> findByClienteRecientes(
        @Param("clienteId") Long clienteId,
        @Param("desde") LocalDateTime desde);
}
