// Apartado 17.5.2: Proyecciones reactivas
package com.empresa.pedidos.consultas;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

import com.empresa.pedidos.dominio.PedidoConfirmado;
import com.empresa.pedidos.dominio.PedidoCreado;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class PedidoResumenProyector {

    private final PedidoResumenRepository
        repo;

    @TransactionalEventListener(
        phase = AFTER_COMMIT)
    @Transactional(
        propagation = REQUIRES_NEW)
    public void on(PedidoCreado ev) {
        // Evento repetido: no se pisa
        // un resumen más avanzado
        if (repo.existsById(
                ev.pedidoId())) {
            return;
        }
        PedidoResumen resumen =
            new PedidoResumen();
        resumen.setId(ev.pedidoId());
        resumen.setEstado("BORRADOR");
        resumen.setTotal(BigDecimal.ZERO);
        resumen.setNumLineas(0);
        repo.save(resumen);
    }

    @TransactionalEventListener(
        phase = AFTER_COMMIT)
    @Transactional(
        propagation = REQUIRES_NEW)
    public void on(PedidoConfirmado ev) {
        repo.findById(ev.pedidoId())
            .ifPresent(r -> {
                r.setEstado("CONFIRMADO");
                r.setTotal(
                    ev.total().getImporte());
                r.setFechaConfirmacion(
                    ev.timestamp());
                repo.save(r);
            });
    }
}
