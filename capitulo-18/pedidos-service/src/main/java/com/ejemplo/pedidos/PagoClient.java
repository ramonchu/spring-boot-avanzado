// Añadido: sin pasarela real: siempre acepta.
package com.ejemplo.pedidos;

import org.springframework.stereotype.Component;

@Component
public class PagoClient {

    public PagoDto cobrar(PagoRequest req) {
        return new PagoDto(req.pedidoId(), "ACEPTADO en " + Thread.currentThread().getName());
    }
}
