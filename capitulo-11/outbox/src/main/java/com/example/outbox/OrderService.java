// Apartado 11.7: El Outbox Pattern: atomicidad entre BD y mensajería
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.example.outbox;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final OutboxRepository outboxRepo;
    private final ObjectMapper mapper;

    // --- Del libro, 11.7
    @Transactional
    public void crearOrden(
            OrderRequest request) {
        // Persistir la orden
        Order order = orderRepo.save(
            toEntity(request));

        // Escribir en el outbox dentro
        // de la misma transacción
        OutboxMessage msg = new OutboxMessage();
        msg.setTopic("orders");
        msg.setMessageKey(
            order.getId().toString());
        msg.setPayload(serialize(
            new OrderCreatedEvent(
                order.getId(),
                request.customer())));
        msg.setCreatedAt(Instant.now());
        msg.setPublished(false);
        outboxRepo.save(msg);
        // Si esta transacción hace rollback,
        // el outbox message también se revierte.
        // No hay inconsistencia posible.
    }
    // --- Fin

    private Order toEntity(OrderRequest r) {
        return new Order(r.customer());
    }

    private String serialize(Object evento) {
        try {
            return mapper.writeValueAsString(evento);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException(e);
        }
    }
}
