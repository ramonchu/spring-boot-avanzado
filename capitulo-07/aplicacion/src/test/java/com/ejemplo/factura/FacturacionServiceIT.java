// Apartado 7.3.5: WireMock para simular APIs externas
package com.ejemplo.factura;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;

@SpringBootTest(webEnvironment = RANDOM_PORT,
    properties = "clientes.url="
        + "http://localhost:${wiremock.server.port}")
@AutoConfigureWireMock(port = 0) // puerto dinámico
class FacturacionServiceIT {

    @Autowired FacturacionService facturacionService;

    @Test
    void should_crearFactura_when_clienteActivo() {
        // Simular respuesta del servicio de clientes
        stubFor(get(urlEqualTo("/clientes/123"))
            .willReturn(aResponse()
                .withStatus(200)
                .withHeader("Content-Type",
                    "application/json")
                .withBody("{\"id\":123,"
                    + "\"activo\":true,"
                    + "\"nombre\":\"Empresa SA\"}")));

        var factura = facturacionService
            .crearFactura(123L, List.of(
                new LineaFactura("Producto A", 100.0)));

        assertThat(factura.cliente())
            .isEqualTo("Empresa SA");
        assertThat(factura.total())
            .isEqualTo(100.0);

        // Verificar que se llamó al servicio externo
        verify(getRequestedFor(
            urlEqualTo("/clientes/123")));
    }

    @Test
    void should_lanzarExcepcion_when_clienteNoDisponible() {
        stubFor(get(urlEqualTo("/clientes/456"))
            .willReturn(aResponse()
                .withStatus(503)
                .withFixedDelay(5000))); // 503 con retardo

        assertThatThrownBy(() ->
            facturacionService.crearFactura(456L,
                List.of()))
            .isInstanceOf(ServicioNoDisponibleException.class);
    }
}
