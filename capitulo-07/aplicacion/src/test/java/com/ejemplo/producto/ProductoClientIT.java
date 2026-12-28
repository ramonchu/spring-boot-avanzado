// Apartado 7.7: Contract Testing con Spring Cloud Contract
package com.ejemplo.producto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.cloud.contract.stubrunner.spring.StubRunnerProperties.StubsMode.CLASSPATH;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.contract.stubrunner.spring.AutoConfigureStubRunner;

// test en el consumidor usando el stub generado
@SpringBootTest
@AutoConfigureStubRunner(
    ids = "com.empresa:servicio-productos:+:stubs:8080",
    stubsMode = CLASSPATH)
class ProductoClientIT {

    @Autowired ProductoClient client;

    @Test
    void should_obtenerProducto() {
        var producto = client.buscar(1L);
        assertThat(producto.nombre())
            .isEqualTo("Teclado");
    }
}
