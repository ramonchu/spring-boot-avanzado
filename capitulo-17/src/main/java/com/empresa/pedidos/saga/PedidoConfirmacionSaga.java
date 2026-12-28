// Apartado 17.6.2: El Saga pattern para transacciones distribuidas
package com.empresa.pedidos.saga;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

import com.empresa.pedidos.dominio.PedidoConfirmado;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

// Saga de confirmación de pedido
// (coreografía basada en eventos)
@Component
@RequiredArgsConstructor
public class PedidoConfirmacionSaga {

    private final InventarioService
        inventarioService;
    private final PagoService pagoService;
    private final PedidoService
        pedidoService;

    // Paso 1: Pedido confirmado → reservar stock
    @TransactionalEventListener(
        phase = AFTER_COMMIT)
    @Transactional(
        propagation = REQUIRES_NEW)
    public void onPedidoConfirmado(
            PedidoConfirmado ev) {
        inventarioService.reservar(
            ev.pedidoId(),
            ev.total().getImporte());
    }

    // Paso 2: Stock reservado → procesar pago
    @TransactionalEventListener(
        phase = AFTER_COMMIT)
    @Transactional(
        propagation = REQUIRES_NEW)
    public void onStockReservado(
            StockReservado ev) {
        pagoService.procesar(
            ev.pedidoId(),
            ev.importe());
    }

    // Compensación: pago fallido → liberar stock
    @TransactionalEventListener(
        phase = AFTER_COMMIT)
    @Transactional(
        propagation = REQUIRES_NEW)
    public void onPagoFallido(
            PagoFallido ev) {
        inventarioService.liberar(
            ev.pedidoId());
        pedidoService.cancelar(
            ev.pedidoId(),
            "Pago rechazado");
    }
}
