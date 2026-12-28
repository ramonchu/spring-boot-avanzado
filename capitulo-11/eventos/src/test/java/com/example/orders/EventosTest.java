// Añadido: prueba del apartado 11.2.
package com.example.orders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.transaction.support.TransactionTemplate;

@SpringBootTest
class EventosTest {

    @Autowired
    OrderService orders;
    @Autowired
    TransactionTemplate tx;
    @MockitoSpyBean
    AuditService audit;
    @MockitoSpyBean
    NotificationListener notificaciones;

    @Test
    void los_dos_listeners_reciben_el_evento() {
        var orden = orders.createOrder(new OrderRequest("Ana", 120));
        verify(notificaciones).on(new OrderCreatedEvent(orden.getId(), "Ana"));
        verify(audit).log(orden.getId());
    }

    @Test
    void sin_commit_no_se_audita() {
        tx.executeWithoutResult(estado -> {
            orders.createOrder(new OrderRequest("Luis", 10));
            estado.setRollbackOnly();
        });
        verify(notificaciones).on(any());
        verify(audit, never()).log(any());
    }
}
