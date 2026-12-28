// Apartado 8.5.1: Logback y configuración avanzada
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo;

import static net.logstash.logback.argument.StructuredArguments.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PedidoController {

    private static final Logger log = LoggerFactory.getLogger(PedidoController.class);

    private final OrderService orders;

    public PedidoController(OrderService orders) {
        this.orders = orders;
    }

    @PostMapping("/api/pedidos")
    Pedido crear(@RequestBody OrderRequest req) {
        long inicio = System.nanoTime();
        var o = orders.create(req);
        var pedido = new Pedido(o.id(), o.clienteId(), o.total());
        long duracion = (System.nanoTime() - inicio) / 1_000_000;
        // --- Del libro, 8.5.1
        log.info("Pedido procesado",
            kv("pedidoId", pedido.getId()),
            kv("clienteId", pedido.getClienteId()),
            kv("importe", pedido.getTotal()),
            kv("duracionMs", duracion));
        // --- Fin
        return pedido;
    }
}
