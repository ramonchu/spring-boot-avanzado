// Añadido: crea el pedido 1 al arrancar.
package com.empresa.pedidos;

import com.empresa.pedidos.dominio.modelo.LineaPedido;
import com.empresa.pedidos.dominio.modelo.Money;
import com.empresa.pedidos.dominio.modelo.Pedido;
import com.empresa.pedidos.dominio.puerto.salida.PedidoRepository;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatosDeEjemplo {

    @Bean
    CommandLineRunner pedidoUno(PedidoRepository repo) {
        return args -> repo.guardar(new Pedido(null, List.of(new LineaPedido("Teclado",
            new Money(new BigDecimal("49.99"), Currency.getInstance("EUR")), 2))));
    }
}
