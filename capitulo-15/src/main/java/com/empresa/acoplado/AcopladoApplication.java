// Añadido: el punto de partida del capítulo, antes de separar el dominio.
package com.empresa.acoplado;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AcopladoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AcopladoApplication.class, args);
    }

    @Bean
    CommandLineRunner datos(PedidoJpaRepository repo) {
        return args -> repo.save(new PedidoEntity("BORRADOR", "ana@example.com"));
    }
}
