// Añadido: sin pasarela real: rechaza los importes de más de 1.000 euros.
package com.empresa.pedidos;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class PagoService {

    public void cobrar(Long clienteId, BigDecimal importe) {
        if (importe.compareTo(new BigDecimal("1000")) > 0) {
            throw new IllegalStateException("Pago rechazado");
        }
    }
}
