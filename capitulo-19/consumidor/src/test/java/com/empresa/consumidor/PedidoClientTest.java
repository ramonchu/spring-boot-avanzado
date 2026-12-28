// Apartado 19.7.1: Spring Cloud Contract
package com.empresa.consumidor;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.contract.stubrunner.spring.AutoConfigureStubRunner;
import org.springframework.cloud.contract.stubrunner.spring.StubRunnerProperties;

// Test del consumidor usando el stub
@SpringBootTest
@AutoConfigureStubRunner(
    ids = "com.empresa:pedidos-service:+:"
        + "stubs:8080",
    stubsMode = StubRunnerProperties
        .StubsMode.LOCAL)
public class PedidoClientTest {

    @Autowired
    private PedidoClient client;

    @Test
    void debeObtenerPedido() {
        PedidoDto pedido =
            client.obtener(42L);

        assertThat(pedido.id())
            .isEqualTo(42L);
        assertThat(pedido.estado())
            .isEqualTo("CONFIRMADO");
    }
}
