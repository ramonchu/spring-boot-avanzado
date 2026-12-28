// Añadido: el texto lo da por hecho
package com.ejemplo.personalizacion;

import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.ApplicationListener;

public class MiListener implements ApplicationListener<ApplicationStartedEvent> {

    static int avisos;

    @Override
    public void onApplicationEvent(ApplicationStartedEvent event) {
        avisos++;
    }
}
