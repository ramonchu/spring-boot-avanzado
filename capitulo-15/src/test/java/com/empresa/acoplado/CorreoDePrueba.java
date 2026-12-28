// Añadido: para que PedidoServiceTest no necesite un servidor SMTP.
package com.empresa.acoplado;

import static org.mockito.Mockito.mock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;

@Configuration
class CorreoDePrueba {

    @Bean
    JavaMailSender correo() {
        return mock(JavaMailSender.class);
    }
}
