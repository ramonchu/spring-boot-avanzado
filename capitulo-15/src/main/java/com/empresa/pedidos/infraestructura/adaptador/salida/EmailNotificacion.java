// Añadido: el texto lo da por hecho
package com.empresa.pedidos.infraestructura.adaptador.salida;

import com.empresa.pedidos.dominio.modelo.Pedido;
import com.empresa.pedidos.dominio.puerto.salida.NotificacionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificacion implements NotificacionService {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificacion.class);

    private final JavaMailSender mailSender;
    private final String avisos;

    public EmailNotificacion(JavaMailSender mailSender, @Value("${pedidos.avisos}") String avisos) {
        this.mailSender = mailSender;
        this.avisos = avisos;
    }

    @Override
    public void notificarConfirmacion(Pedido pedido) {
        var msg = new SimpleMailMessage();
        msg.setTo(avisos);
        msg.setSubject("Pedido confirmado");
        msg.setText("Pedido " + pedido.getId() + ": " + pedido.calcularTotal().importe());
        try {
            mailSender.send(msg);
        } catch (MailException e) {
            log.warn("No se ha podido avisar del pedido {}: {}", pedido.getId(), e.getMessage());
        }
    }
}
