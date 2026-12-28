// Apartado 7.2.2: Configuración de test con @TestConfiguration
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@SpringBootTest
class PedidoServiceTest {
    @TestConfiguration
    static class Cfg {
        @Bean
        public Notificador notificador() {
            return p -> System.out.println(
                "Test: " + p.getId());
        }
    }
    @Autowired PedidoService service;

    @Test
    void should_processPedido() {
        var r = service.procesar(
            new Pedido("CLI-001"));
        assertThat(r.getEstado())
            .isEqualTo("PROCESADO");
    }
}
