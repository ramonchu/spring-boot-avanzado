// Añadido: prueba de los apartados 19.3 y 19.4, con el servidor gRPC en el mismo proceso.
package com.empresa.inventario;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.empresa.inventario.grpc.InventarioServiceGrpc;
import com.empresa.inventario.grpc.StockRequest;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = {"grpc.server.port=-1", "grpc.server.in-process-name=prueba",
    "grpc.client.local.address=in-process:prueba"})
@AutoConfigureMockMvc
class InventarioTest {

    @GrpcClient("local")
    InventarioServiceGrpc.InventarioServiceBlockingStub stub;
    @Autowired
    MockMvc mvc;

    @Test
    void el_mismo_stock_por_rest_y_por_grpc() throws Exception {
        mvc.perform(post("/api/inventario/reservar").contentType(MediaType.APPLICATION_JSON)
            .content("{\"productoId\":1,\"cantidad\":3}")).andExpect(status().isOk());
        var respuesta = stub.consultarStock(StockRequest.newBuilder().setProductoId(1).build());
        assertThat(respuesta.getDisponible()).isEqualTo(7);
        mvc.perform(delete("/api/inventario/1/reserva/1")).andExpect(status().isOk());
        mvc.perform(get("/api/inventario/1/stock"))
            .andExpect(jsonPath("$.disponible").value(10));
    }
}
