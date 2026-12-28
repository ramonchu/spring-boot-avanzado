// Apartado 16.6.2: Listeners y consistencia eventual
package com.empresa.ventas.aplicacion;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

import com.empresa.ventas.dominio.modelo.PedidoConfirmado;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class PedidoEventos {

    private final EmailService email;
    private final InventarioService inventario;

    // Se ejecuta DESPUÉS del commit:
    // solo si la transacción tuvo éxito
    @TransactionalEventListener(
        phase = AFTER_COMMIT)
    public void onPedidoConfirmado(
            PedidoConfirmado evento) {
        email.enviarConfirmacion(
            evento.pedidoId(),
            evento.total());
    }

    // Inventario es otro aggregate: se
    // reserva tras el commit, como una
    // saga, en una transacción nueva
    @TransactionalEventListener(
        phase = AFTER_COMMIT)
    @Transactional(
        propagation = REQUIRES_NEW)
    public void reservarStock(
            PedidoConfirmado evento) {
        inventario.reservar(
            evento.pedidoId());
    }
}
