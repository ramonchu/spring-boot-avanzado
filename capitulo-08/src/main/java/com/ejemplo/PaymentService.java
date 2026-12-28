// Apartado 8.4.3: Propagación de contexto
package com.ejemplo;

import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
  private final ObservationRegistry obs;
  public PaymentService(
      ObservationRegistry obs) {
    this.obs = obs;
  }
  public Receipt charge(PaymentRequest req) {
    return Observation
        .createNotStarted(
            "payment.charge", obs)
        .lowCardinalityKeyValue(
            "method", req.method())
        .observe(() -> processPayment(req));
  }

  // Añadido: la lógica de cada aplicación
  private Receipt processPayment(PaymentRequest req) {
    return new Receipt(req.amount());
  }
}
