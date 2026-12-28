// Apartado 15.2.2: Dificultades para testear
package com.empresa.acoplado;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PedidoServiceTest {

    @Autowired
    private PedidoService service;

    // Test que requiere BD, correo y contexto
    // completo de Spring para validar
    // una regla de negocio trivial
    @Test
    void confirmar_cambia_estado() {
        service.confirmarPedido(1L);
        // ...
    }
}
