// Apartado 4.8.2: El contexto de persistencia y por qué @Transactional debe estar en el
//   servicio
// Apartado 4.8.1: @Transactional en detalle
package com.ejemplo;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// CORRECTO: @Transactional en el servicio
@Service
public class PedidoService {

    @Transactional(readOnly = true)
    public List<String> obtenerProductos(
            Long pedidoId) {
        Pedido p = pedidoRepo
            .findById(pedidoId)
            .orElseThrow();
        // Las líneas son lazy pero el
        // contexto de persistencia sigue
        // abierto gracias a @Transactional
        return p.getLineas().stream()
            .map(l -> l.getProducto()
                .getNombre())
            .toList();
    }

    // Añadido: las dependencias
    private final PedidoRepository pedidoRepo;
    private final StockService stockService;

    public PedidoService(PedidoRepository pedidoRepo, StockService stockService) {
        this.pedidoRepo = pedidoRepo;
        this.stockService = stockService;
    }

    // --- Del libro, 4.8.1
    @Transactional(
        timeout = 10,
        rollbackFor = Exception.class,
        noRollbackFor =
            StockInsuficienteException.class)
    public Pedido confirmar(Long pedidoId) {
        Pedido p = pedidoRepo
            .findById(pedidoId).orElseThrow();
        stockService.reservar(p.getLineas());
        p.setEstado(EstadoPedido.CONFIRMADO);
        return pedidoRepo.save(p);
    }
    // --- Fin
}
