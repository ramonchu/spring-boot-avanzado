// Apartado 15.3.1: Puertos de entrada y de salida
package com.empresa.pedidos.dominio.puerto.salida;

import com.empresa.pedidos.dominio.modelo.Pedido;
import java.util.Optional;

// Puerto de salida: repositorio
public interface PedidoRepository {
    Optional<Pedido> buscarPorId(Long id);
    Pedido guardar(Pedido pedido);
}
