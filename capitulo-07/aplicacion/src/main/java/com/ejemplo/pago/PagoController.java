// Añadido: el texto lo da por hecho
package com.ejemplo.pago;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PagoController {

    private final PagoService pagoService;
    private final AuditoriaService auditoria;

    public PagoController(PagoService pagoService, AuditoriaService auditoria) {
        this.pagoService = pagoService;
        this.auditoria = auditoria;
    }

    @PostMapping("/api/pagos")
    Pago pagar(@RequestBody PagoRequest request) {
        Pago pago = pagoService.procesar(request);
        auditoria.registrar(pago);
        return pago;
    }
}
