// Apartado 17.3.2: Modelo de consultas y proyecciones
package com.empresa.pedidos.consultas;

import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

interface PedidoResumenRepository
        extends JpaRepository<
            PedidoResumen, Long> {

    @Query("""
        SELECT p FROM PedidoResumen p
        WHERE (:estado IS NULL
            OR p.estado = :estado)
        AND p.fechaConfirmacion
            BETWEEN :desde AND :hasta
        """)
    Page<PedidoResumenDto>
    findByEstadoAndFecha(
        @Param("estado") String estado,
        @Param("desde") LocalDateTime desde,
        @Param("hasta") LocalDateTime hasta,
        Pageable pageable);

    Optional<PedidoDetalleDto>
    findDetalleById(Long id);
}
