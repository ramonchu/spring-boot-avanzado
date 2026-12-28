// Añadido: con el nombre completo de cada bean, porque el capítulo tiene dos clases
//   PedidoService.
package com.empresa.pedidos;

import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.FullyQualifiedAnnotationBeanNameGenerator;

@SpringBootApplication(nameGenerator = FullyQualifiedAnnotationBeanNameGenerator.class)
public class PedidosApplication {

    public static void main(String[] args) {
        SpringApplication.run(PedidosApplication.class, args);
    }

    // Los pedidos 1 y 2, en borrador
    @Bean
    CommandLineRunner datos(PedidoRepository repo) {
        return args -> repo.saveAll(List.of(new Pedido(), new Pedido()));
    }
}
