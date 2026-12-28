// Apartado 15.5.2: Tests unitarios del dominio
package com.empresa.pedidos.dominio.modelo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;
import org.junit.jupiter.api.Test;

public class PedidoTest {

    public static LineaPedido lineaEjemplo() {
        return new LineaPedido("Teclado",
            new Money(new BigDecimal("49.99"),
                Currency.getInstance("EUR")), 2);
    }

    @Test
    void confirmar_cambia_estado() {
        Pedido pedido = new Pedido(1L,
            List.of(lineaEjemplo()));

        pedido.confirmar();

        assertThat(pedido.getEstado())
            .isEqualTo(Estado.CONFIRMADO);
    }

    @Test
    void confirmar_pedido_ya_confirmado_lanza() {
        Pedido pedido = new Pedido(1L,
            List.of(lineaEjemplo()));
        pedido.confirmar();

        assertThatThrownBy(
            pedido::confirmar)
            .isInstanceOf(
                EstadoInvalidoException.class);
    }
}
