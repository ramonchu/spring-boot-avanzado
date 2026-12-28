// Apartado 11.2.1: Publicación y escucha de eventos
package com.example.orders;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepo;
    private final ApplicationEventPublisher
        publisher;
    @Transactional
    public Order createOrder(OrderRequest r) {
        Order o = orderRepo.save(toEntity(r));
        publisher.publishEvent(
            new OrderCreatedEvent(
                o.getId(), r.customer()));
        return o;
    }

    // Añadido
    private Order toEntity(OrderRequest r) {
        return new Order(r.customer(), r.total());
    }
}
