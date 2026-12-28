// Añadido: otra aplicación, porque su restClientBuilder sustituye al de ClientesConfig.
package com.empresa.apache;

import com.empresa.consumidor.PedidoClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import(PedidoClient.class)
public class ApacheApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApacheApplication.class, args);
    }
}
