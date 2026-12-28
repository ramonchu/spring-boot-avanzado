// Añadido: el texto lo da por hecho
package com.example.outbox;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
