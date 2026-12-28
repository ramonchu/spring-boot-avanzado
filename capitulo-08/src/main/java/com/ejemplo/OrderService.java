// Apartado 8.3.1: Contadores, gauges y timers
package com.ejemplo;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
  private final Counter placed;
  private final Timer processing;
  private final AtomicInteger queueSize = new AtomicInteger();
  public OrderService(MeterRegistry reg) {
    this.placed = Counter
        .builder("orders.placed")
        .tag("source", "api")
        .register(reg);
    this.processing = Timer
        .builder("orders.processing")
        .register(reg);
    Gauge.builder("orders.queue",
            queueSize,
            AtomicInteger::doubleValue)
        .register(reg);
  }
  public Order create(OrderRequest req) {
    return processing.record(() -> {
      Order o = processOrder(req);
      placed.increment();
      return o;
    });
  }

  // Añadido: la lógica de cada aplicación
  private Order processOrder(OrderRequest req) {
    return new Order(1L, req.clienteId(), req.total());
  }
}
