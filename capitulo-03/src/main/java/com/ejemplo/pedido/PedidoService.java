// Apartado 3.4.1: Inyección por constructor
package com.ejemplo.pedido;

import com.ejemplo.notificacion.NotificacionService;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final PedidoRepository repo;
    private final NotificacionService notif;

    public PedidoService(
            PedidoRepository repo,
            NotificacionService notif) {
        this.repo = repo;
        this.notif = notif;
    }

    // Añadido: el método que prueba el test del apartado 3.1
    public Pedido confirmar(Long id) {
        Pedido pedido = repo.findById(id).orElseThrow();
        pedido.setEstado("CONFIRMADO");
        notif.notificarTodos("Pedido " + id + " confirmado");
        return pedido;
    }
}
