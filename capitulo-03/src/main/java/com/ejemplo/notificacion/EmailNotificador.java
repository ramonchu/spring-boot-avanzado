// Apartado 3.9.1: @Qualifier y @Primary
package com.ejemplo.notificacion;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service @Primary
public class EmailNotificador
    implements Notificador {
    public void enviar(String msg) { }
}
