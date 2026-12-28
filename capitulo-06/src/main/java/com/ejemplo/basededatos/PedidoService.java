// Apartado 6.4.2: Seguridad a nivel de método con @PreAuthorize
package com.ejemplo.basededatos;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {
    @PreAuthorize("hasRole('ADMIN')")
    public void eliminarPedido(Long id) {}

    @PreAuthorize(
      "#uid == authentication.principal.id")
    public List<Pedido> misPedidos(Long uid) {
        return pedidoRepo.findByUserId(uid);
    }

    // Añadido
    private final PedidoRepository pedidoRepo;

    public PedidoService(PedidoRepository pedidoRepo) {
        this.pedidoRepo = pedidoRepo;
    }
}
