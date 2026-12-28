// Apartado 1.3.6: ApplicationReadyEvent
package com.ejemplo.arranque;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class ArranqueListener
    implements ApplicationListener<
        ApplicationReadyEvent> {

    private final ServicioDescubrimiento descubrimiento;

    public ArranqueListener(
            ServicioDescubrimiento descubrimiento) {
        this.descubrimiento = descubrimiento;
    }

    @Override
    public void onApplicationEvent(
            ApplicationReadyEvent event) {
        descubrimiento.registrar(
            "mi-servicio",
            "localhost",
            8080
        );
    }
}
