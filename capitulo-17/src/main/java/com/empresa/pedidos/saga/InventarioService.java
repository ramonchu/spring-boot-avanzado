// Añadido: el texto lo da por hecho
package com.empresa.pedidos.saga;

import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventarioService {

    private final ApplicationEventPublisher publisher;

    public void reservar(Long pedidoId, BigDecimal importe) {
        log.info("Stock reservado para el pedido {}", pedidoId);
        publisher.publishEvent(new StockReservado(pedidoId, importe));
    }

    public void liberar(Long pedidoId) {
        log.info("Stock liberado del pedido {}", pedidoId);
    }
}
