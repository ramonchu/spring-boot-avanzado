// Añadido: el texto lo da por hecho
package com.ejemplo.pago;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AuditoriaService {

    private static final Logger log = LoggerFactory.getLogger(AuditoriaService.class);

    public void registrar(Pago pago) {
        log.info("Pago {} de {}", pago.estado(), pago.importe());
    }
}
