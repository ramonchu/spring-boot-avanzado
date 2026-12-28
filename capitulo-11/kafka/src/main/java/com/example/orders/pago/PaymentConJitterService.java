// Apartado 11.6.3: Política de reintentos
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.example.orders.pago;

import lombok.RequiredArgsConstructor;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentConJitterService {

    private final PaymentGateway paymentGateway;

    @Retryable(retryFor = PaymentException.class, maxAttempts = 3, backoff =
        // --- Del libro, 11.6.3
        @Backoff(
            delay = 1000,
            multiplier = 2,
            maxDelay = 30000,
            random = true)
        // --- Fin
    )
    public void charge(Payment p) {
        paymentGateway.process(p);
    }
}
