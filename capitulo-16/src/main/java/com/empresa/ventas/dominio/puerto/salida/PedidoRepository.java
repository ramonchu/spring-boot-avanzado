// Apartado 16.5.1: Interfaz de repositorio en el dominio
package com.empresa.ventas.dominio.puerto.salida;

import com.empresa.ventas.dominio.modelo.ClienteId;
import com.empresa.ventas.dominio.modelo.Pedido;
import com.empresa.ventas.dominio.modelo.PedidoId;
import java.util.List;
import java.util.Optional;

// En el paquete dominio/puerto/salida
public interface PedidoRepository {
    Optional<Pedido> buscarPorId(PedidoId id);
    List<Pedido> pendientesDeExpedicion();
    List<Pedido> delCliente(ClienteId id);
    Pedido guardar(Pedido pedido);
    void eliminar(PedidoId id);
}
