// Apartado 20.9.2: Gestión de logs en un entorno multi-servicio
package com.empresa.pedidos.logs;

import com.empresa.pedidos.PedidoDto;
import com.empresa.pedidos.PedidoNoEncontrado;
import com.empresa.pedidos.PedidoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

// Logging estructurado con contexto
@Service
public class PedidoService {

    private static final Logger log =
        LoggerFactory.getLogger(
            PedidoService.class);

    public PedidoDto confirmar(
            Long pedidoId) {
        // MDC para añadir contexto
        // a todos los logs del método
        MDC.put("pedidoId",
            pedidoId.toString());
        try {
            log.info(
                "Iniciando confirmación");
            PedidoDto pedido =
                ejecutar(pedidoId);
            log.info(
                "Pedido confirmado "
                + "exitosamente");
            return pedido;
        } finally {
            MDC.remove("pedidoId");
        }
    }

    // Añadido
    private final PedidoRepository repo;

    public PedidoService(PedidoRepository repo) {
        this.repo = repo;
    }

    private PedidoDto ejecutar(Long pedidoId) {
        var pedido = repo.buscarPorId(pedidoId)
            .orElseThrow(() -> new PedidoNoEncontrado(pedidoId));
        pedido.confirmar();
        repo.save(pedido);
        return new PedidoDto(pedido.getId(), pedido.getEstado());
    }
}
