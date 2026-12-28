// Apartado 4.3.1: CrudRepository, JpaRepository y PagingAndSortingRepository
// Apartado 4.3.2: Consultas derivadas del nombre del método
// Apartado 4.4.1: @Query con JPQL y SQL nativo
// Apartado 4.7.1: Proyecciones basadas en interfaz
// Apartado 4.9: Paginación: Page frente a Slice
package com.ejemplo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ClienteRepository
    extends JpaRepository<Cliente, Long> {

    // --- Del libro, 4.3.2
    List<Cliente> findByEmailAndActivo(
        String email, boolean activo);
    Optional<Cliente> findByDni(String dni);
    List<Cliente>
        findTop5ByOrderByFechaAltaDesc();
    long countByActivoTrue();
    // --- Fin

    // --- Del libro, 4.4.1
    @Modifying @Transactional
    @Query("""
        UPDATE Cliente c SET c.activo = false
        WHERE c.ultimoAcceso < :limite
        """)
    int desactivarInactivos(
        @Param("limite") LocalDate limite);
    // --- Fin

    // --- Del libro, 4.7.1
    // En el repositorio:
    List<ClienteResumen> findByActivoTrue();
    // --- Fin

    // --- Del libro, 4.9
    // Devuelve Page con información de total
    Page<Cliente> findByActivoTrue(
        Pageable pageable);
    // --- Fin

    // Añadido: para la proyección abierta ClienteCompleto
    List<ClienteCompleto> findByNombre(String nombre);
}
