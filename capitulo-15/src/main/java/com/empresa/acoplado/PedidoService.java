// Apartado 15.2.1: Dependencias directas al framework
package com.empresa.acoplado;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    @Autowired
    private PedidoJpaRepository repo;

    @Autowired
    private JavaMailSender mailSender;

    public void confirmarPedido(Long id) {
        PedidoEntity entity =
            repo.findById(id)
                .orElseThrow();
        entity.setEstado("CONFIRMADO");
        repo.save(entity);

        SimpleMailMessage msg =
            new SimpleMailMessage();
        msg.setTo(entity.getEmail());
        msg.setSubject("Pedido confirmado");
        msg.setText("Tu pedido está confirmado");
        mailSender.send(msg);
    }
}
