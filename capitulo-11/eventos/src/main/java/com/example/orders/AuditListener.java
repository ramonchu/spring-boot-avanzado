// Apartado 11.2.2: Eventos transaccionales
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.example.orders;

import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class AuditListener {

    private final AuditService auditService;

    // --- Del libro, 11.2.2
    @TransactionalEventListener(
        phase = AFTER_COMMIT)
    public void audit(OrderCreatedEvent e) {
        auditService.log(e.orderId());
    }
    // --- Fin
}
