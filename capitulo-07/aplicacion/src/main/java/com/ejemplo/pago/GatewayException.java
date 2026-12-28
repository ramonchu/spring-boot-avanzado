// Añadido: el texto lo da por hecho
package com.ejemplo.pago;

public class GatewayException extends RuntimeException {

    public GatewayException(Throwable causa) {
        super("La pasarela de pago no responde", causa);
    }
}
