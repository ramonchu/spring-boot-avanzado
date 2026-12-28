// Apartado 19.6.2: Sagas y compensaciones
package com.empresa.pedidos;

import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class ConfirmarPedidoSaga {

    private final InventarioService inventario;
    private final PagoService pagos;
    private final PedidoRepository repo;
    private final StreamBridge bridge;

    @Transactional
    public void ejecutar(Long pedidoId) {
        Pedido pedido = repo
            .buscarPorId(pedidoId)
            .orElseThrow();

        // Paso 1: reservar stock
        String reservaId;
        try {
            reservaId = inventario
                .reservar(pedidoId,
                    pedido.getLineas());
        } catch (Exception e) {
            pedido.marcarFallido(
                "Sin stock disponible");
            repo.guardar(pedido);
            return;
        }

        // Paso 2: procesar pago
        try {
            pagos.cobrar(
                pedido.getClienteId(),
                pedido.calcularTotal());
        } catch (Exception e) {
            // Compensación: liberar reserva
            inventario.liberar(reservaId);
            pedido.marcarFallido(
                "Pago rechazado");
            repo.guardar(pedido);
            return;
        }

        // Todos los pasos exitosos
        pedido.confirmar();
        repo.guardar(pedido);
        bridge.send(
            "pedidoConfirmado-out-0",
            new PedidoConfirmadoEvent(
                pedidoId,
                pedido.calcularTotal(),
                pedido.getClienteId(),
                Instant.now()));
    }
}
