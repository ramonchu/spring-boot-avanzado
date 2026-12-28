// Añadido: el texto lo da por hecho
package com.ejemplo;

import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final PedidoRepository repo;
    private final Notificador notificador;

    public PedidoService(PedidoRepository repo, Notificador notificador) {
        this.repo = repo;
        this.notificador = notificador;
    }

    public Pedido crear(String clienteId) {
        return repo.save(new Pedido(clienteId));
    }

    public Pedido procesar(Pedido pedido) {
        pedido.setEstado("PROCESADO");
        Pedido guardado = repo.save(pedido);
        notificador.notificar(guardado);
        return guardado;
    }
}
