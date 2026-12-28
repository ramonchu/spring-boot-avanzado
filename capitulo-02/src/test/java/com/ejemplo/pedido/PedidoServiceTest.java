// Apartado 2.2.1: Activación y composición de perfiles
package com.ejemplo.pedido;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles({"test", "h2"})
class PedidoServiceTest {

    @Autowired
    private PedidoService servicio;

    @Test
    void crearPedido() {
        Pedido p = servicio.crear("A-100");
        assertThat(p.getId()).isNotNull();
    }
}
