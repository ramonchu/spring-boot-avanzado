// Apartado 7.2.1: @SpringBootTest y el contexto de aplicación
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;

@SpringBootTest(
    webEnvironment = WebEnvironment.RANDOM_PORT)
class PedidoIntegrationTest {
    @Autowired
    TestRestTemplate restTemplate;
    @Test
    void should_createPedido() {
        var dto = new PedidoDto("CLI-001");
        var resp = restTemplate.postForEntity(
            "/api/pedidos",
            dto, PedidoDto.class);
        assertThat(resp.getStatusCode())
            .isEqualTo(HttpStatus.CREATED);
    }
}
