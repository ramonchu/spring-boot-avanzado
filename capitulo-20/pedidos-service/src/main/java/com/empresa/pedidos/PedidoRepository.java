// Añadido: el texto lo da por hecho
package com.empresa.pedidos;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    default Optional<Pedido> buscarPorId(Long id) {
        return findById(id);
    }

    long countByEstado(String estado);
}
