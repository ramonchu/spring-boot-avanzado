// Apartado 13.5.1: Fetch strategies y N+1
package com.ejemplo.catalogo;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderRepository
    extends JpaRepository<Order, Long> {
  @EntityGraph(attributePaths={"items"})
  Optional<Order> findById(Long id);
  @Query("""
      SELECT o FROM Order o
      JOIN FETCH o.items
      WHERE o.status = :st""")
  List<Order> findByStatus(
      @Param("st") String st);
}
