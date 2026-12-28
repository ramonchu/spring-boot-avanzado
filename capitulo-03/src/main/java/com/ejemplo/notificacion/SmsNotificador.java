// Apartado 3.9.1: @Qualifier y @Primary
package com.ejemplo.notificacion;

import org.springframework.stereotype.Service;

@Service @Sms
public class SmsNotificador
    implements Notificador {
    public void enviar(String msg) { }
}
