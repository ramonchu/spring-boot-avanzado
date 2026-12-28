// Añadido: el texto lo da por hecho
package com.empresa.pedidos;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    default Optional<Pedido> buscarPorId(Long id) {
        return findById(id);
    }

    default Pedido guardar(Pedido pedido) {
        return save(pedido);
    }

    List<Pedido> findByEstado(String estado);
}
