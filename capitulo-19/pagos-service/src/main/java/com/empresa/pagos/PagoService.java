// Añadido: cada cobro tiene un identificador nuevo.
package com.empresa.pagos;

import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class PagoService {

    public PagoDto cobrar(CobrarRequest req) {
        return new PagoDto(UUID.randomUUID().toString(), req.pedidoId(), req.importe());
    }
}
