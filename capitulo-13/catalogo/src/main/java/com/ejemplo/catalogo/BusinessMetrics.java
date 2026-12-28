// Apartado 13.8.1: Midiendo la efectividad de la caché
package com.ejemplo.catalogo;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class BusinessMetrics {
  private final Counter orders;
  public BusinessMetrics(MeterRegistry r) {
    this.orders = Counter
        .builder("business.orders")
        .register(r);
  }
  public void orderCreated() {
    orders.increment();
  }
}
