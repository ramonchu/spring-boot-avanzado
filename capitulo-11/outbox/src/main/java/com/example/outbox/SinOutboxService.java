// Apartado 11.7: El Outbox Pattern: atomicidad entre BD y mensajería
// Añadido: lo que queda fuera de las marcas «Del libro»
// Lo que el apartado desaconseja, para comparar.
package com.example.outbox;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SinOutboxService {

    private final OrderRepository orderRepo;
    private final KafkaTemplate<String, Object> kafka;

    // --- Del libro, 11.7
    @Transactional
    public void crearOrden(OrderRequest request) {
        Order order = orderRepo.save(
            toEntity(request));
        // ¿Qué pasa si este publish falla
        // después de que el save tuvo éxito?
        kafka.send("orders",
            order.getId().toString(),
            new OrderCreatedEvent(order.getId(),
                request.customer()));
    }
    // --- Fin

    private Order toEntity(OrderRequest r) {
        return new Order(r.customer());
    }
}
