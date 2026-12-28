// Apartado 11.6.4: Idempotencia en consumidores: por qué es necesaria
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.example.orders.idempotencia;

import com.example.orders.event.OrderEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class IdempotentOrderHandler {

    private final MensajesRepository mensajesRepo;

    // --- Del libro, 11.6.4
    @Transactional
    public void handle(OrderEvent event) {
        // Verificar si ya fue procesado
        if (mensajesRepo.existsByMensajeId(
                event.mensajeId())) {
            log.info("Mensaje {} ya procesado, " +
                "ignorando", event.mensajeId());
            return;
        }
        // Procesar el mensaje
        procesarOrden(event);
        // Registrar que fue procesado
        mensajesRepo.save(new MensajeProcesado(
            event.mensajeId()));
    }
    // --- Fin

    private void procesarOrden(OrderEvent event) {
        log.info("Facturada la orden {}", event.orderId());
    }
}
