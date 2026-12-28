// Añadido: el texto lo da por hecho
package com.ejemplo.basededatos;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByUserId(Long userId);
}
