// Añadido: rechaza los importes de más de 1.000 euros.
package com.empresa.pedidos.saga;

import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PagoService {

    private final ApplicationEventPublisher publisher;

    public void procesar(Long pedidoId, BigDecimal importe) {
        if (importe.compareTo(new BigDecimal("1000")) > 0) {
            publisher.publishEvent(new PagoFallido(pedidoId));
            return;
        }
        log.info("Pago del pedido {} aceptado", pedidoId);
    }
}
