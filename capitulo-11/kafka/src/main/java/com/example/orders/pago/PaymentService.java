// Apartado 11.6.3: Política de reintentos
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.example.orders.pago;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final PaymentGateway paymentGateway;

    // --- Del libro, 11.6.3
    @Retryable(
        retryFor = PaymentException.class,
        maxAttempts = 3,
        backoff = @Backoff(
            delay = 1000, multiplier = 2))
    public void charge(Payment p) {
        paymentGateway.process(p);
    }
    @Recover
    public void recover(
            PaymentException ex, Payment p) {
        log.error("Fallo: {}", p.id());
    }
    // --- Fin
}
