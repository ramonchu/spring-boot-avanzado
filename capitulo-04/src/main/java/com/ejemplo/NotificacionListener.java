// Apartado 4.10.2: Publicación de eventos de dominio
package com.ejemplo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class NotificacionListener {
    private static final Logger log =
        LoggerFactory.getLogger(
            NotificacionListener.class);

    @TransactionalEventListener
    public void alConfirmarPedido(
            PedidoConfirmadoEvent ev) {
        log.info("Pedido {} confirmado",
            ev.pedidoId());
    }
}
