// Apartado 19.10.2: Combinando patrones en la práctica
package com.empresa.pedidos;

import jakarta.validation.Valid;
import java.net.URI;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoCommandHandler cmds;
    private final InventarioGrpcClient grpc;
    private final StreamBridge events;

    @PostMapping
    @Transactional
    public ResponseEntity<PedidoCreadoDto>
            crear(
            @Valid @RequestBody
            CrearPedidoRequest req) {
        // REST: recibe petición del cliente

        // gRPC: consulta síncrona de stock
        StockDto stock = grpc
            .consultarStock(
                req.productoId());
        if (!stock.hayDisponible(
                req.cantidad())) {
            return ResponseEntity
                .unprocessableEntity()
                .body(null);
        }

        // Crea el pedido mediante comando
        Long id = cmds.handle(
            new CrearPedidoCommand(req));

        // Kafka: notificación asíncrona
        events.send(
            "pedidoCreado-out-0",
            new PedidoCreadoEvent(id));

        return ResponseEntity
            .created(URI.create(
                "/api/pedidos/" + id))
            .body(new PedidoCreadoDto(id));
    }
}
