// Apartado 7.3.4: @RestClientTest para testear clientes HTTP
package com.ejemplo.pago;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.*;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withException;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import java.net.SocketTimeoutException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.client.RestClientTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;

@RestClientTest(PagoGatewayClient.class)
class PagoGatewayClientTest {

    @Autowired PagoGatewayClient client;
    @Autowired MockRestServiceServer server;

    @Test
    void should_procesarPago_when_exitoso() {
        server.expect(requestTo("/pagos"))
            .andExpect(method(HttpMethod.POST))
            .andExpect(header("Content-Type",
                "application/json"))
            .andRespond(withSuccess(
                "{\"estado\":\"APROBADO\","
                + "\"transaccionId\":\"TXN-001\"}",
                MediaType.APPLICATION_JSON));

        var resultado = client.procesar(
            new PagoRequest("CLI-001", 100.0));

        assertThat(resultado.estado())
            .isEqualTo("APROBADO");
        server.verify();
    }

    @Test
    void should_lanzarExcepcion_when_timeout() {
        server.expect(requestTo("/pagos"))
            .andRespond(withException(
                new SocketTimeoutException("timeout")));

        assertThatThrownBy(() ->
            client.procesar(
                new PagoRequest("CLI-001", 100.0)))
            .isInstanceOf(GatewayException.class);
    }
}
