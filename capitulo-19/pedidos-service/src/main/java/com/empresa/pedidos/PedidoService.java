// Apartado 19.5.2: Kafka y RabbitMQ como transportes
package com.empresa.pedidos;

import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository repo;
    private final StreamBridge bridge;

    public void confirmarPedido(
            Long pedidoId) {
        Pedido pedido = repo
            .buscarPorId(pedidoId)
            .orElseThrow();
        pedido.confirmar();
        repo.guardar(pedido);

        // Publicar evento al topic Kafka
        bridge.send(
            "pedidoConfirmado-out-0",
            new PedidoConfirmadoEvent(
                pedidoId,
                pedido.calcularTotal(),
                pedido.getClienteId(),
                Instant.now()));
    }
}
