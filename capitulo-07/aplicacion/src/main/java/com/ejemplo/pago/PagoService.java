// Añadido: el texto lo da por hecho
package com.ejemplo.pago;

import org.springframework.stereotype.Service;

@Service
public class PagoService {

    private final PagoGatewayClient pasarela;

    public PagoService(PagoGatewayClient pasarela) {
        this.pasarela = pasarela;
    }

    public Pago procesar(PagoRequest request) {
        return new Pago(pasarela.procesar(request).estado(), request.importe());
    }
}
