// Añadido: el texto lo da por hecho
package com.ejemplo.pedido;

import java.util.Optional;

public interface PedidoRepository {

    Optional<Pedido> findById(Long id);
}
