// Apartado 4.4.1: @Query con JPQL y SQL nativo
// Apartado 4.5: El problema de las consultas N+1
// Apartado 4.7.2: Proyecciones con clase DTO
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // --- Del libro, 4.4.1
    @Query("""
        SELECT p FROM Pedido p
        WHERE p.cliente.id = :clienteId
          AND p.estado = :estado
        """)
    List<Pedido> buscarPorClienteYEstado(
        @Param("clienteId") Long clienteId,
        @Param("estado") EstadoPedido estado);

    @Query(
        value = "SELECT * FROM pedidos "
            + "WHERE total > :min",
        nativeQuery = true)
    List<Pedido> pedidosSuperanMinimo(
        @Param("min") BigDecimal min);
    // --- Fin

    // --- Del libro, 4.5
    @Query("""
        SELECT p FROM Pedido p
        JOIN FETCH p.cliente
        WHERE p.estado = :estado
        """)
    List<Pedido> findByEstadoConCliente(
        @Param("estado") EstadoPedido estado);
    // --- Fin

    // --- Del libro, 4.5
    @EntityGraph(attributePaths = {
        "cliente",
        "lineas",
        "lineas.producto"
    })
    @Query("SELECT p FROM Pedido p " +
           "WHERE p.id = :id")
    Optional<Pedido> findByIdConDetalle(
        @Param("id") Long id);
    // --- Fin

    // --- Del libro, 4.7.2
    @Query("""
        SELECT new com.ejemplo.PedidoResumen(
          p.id, p.cliente.nombre, p.total)
        FROM Pedido p
        WHERE p.estado = :estado
        """)
    List<PedidoResumen> resumenPorEstado(
        @Param("estado") EstadoPedido estado);
    // --- Fin
}
