// Añadido: prueba de los apartados 19.4 a 19.6 y 19.10, con Kafka y un servidor gRPC de prueba.
package com.empresa.pedidos;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.empresa.inventario.grpc.InventarioServiceGrpc;
import com.empresa.inventario.grpc.StockRequest;
import com.empresa.inventario.grpc.StockResponse;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.ConfluentKafkaContainer;

@SpringBootTest(properties = "prueba.con-kafka=true")
@AutoConfigureMockMvc
@Testcontainers
@ExtendWith(OutputCaptureExtension.class)
class PedidosIT {

    @Container
    static final ConfluentKafkaContainer KAFKA =
        new ConfluentKafkaContainer("confluentinc/cp-kafka:7.5.0");

    static Server inventario;

    // Diez unidades de cada producto
    @DynamicPropertySource
    static void servicios(DynamicPropertyRegistry registro) throws IOException {
        inventario = ServerBuilder.forPort(0).addService(
            new InventarioServiceGrpc.InventarioServiceImplBase() {
                @Override
                public void consultarStock(StockRequest req, StreamObserver<StockResponse> obs) {
                    obs.onNext(StockResponse.newBuilder().setProductoId(req.getProductoId())
                        .setDisponible(10).build());
                    obs.onCompleted();
                }
            }).build().start();
        registro.add("grpc.client.inventario-service.address",
            () -> "static://localhost:" + inventario.getPort());
        registro.add("spring.cloud.stream.kafka.binder.brokers", KAFKA::getBootstrapServers);
    }

    @AfterAll
    static void parar() {
        inventario.shutdownNow();
    }

    @Autowired
    MockMvc mvc;
    @Autowired
    PedidoRepository repo;
    @Autowired
    PedidoService pedidos;
    @Autowired
    ConfirmarPedidoSaga saga;
    @Autowired
    StreamBridge bridge;

    String leer(String topic) {
        var config = Map.<String, Object>of("bootstrap.servers", KAFKA.getBootstrapServers(),
            "group.id", "prueba-" + topic, "auto.offset.reset", "earliest");
        try (var consumidor = new KafkaConsumer<>(config, new StringDeserializer(),
                new StringDeserializer())) {
            consumidor.subscribe(List.of(topic));
            var texto = new StringBuilder();
            for (int i = 0; i < 20 && texto.isEmpty(); i++) {
                consumidor.poll(Duration.ofSeconds(1)).forEach(r -> texto.append(r.value()));
            }
            return texto.toString();
        }
    }

    @Test
    void crear_consulta_el_stock_por_grpc_y_avisa_por_kafka() throws Exception {
        mvc.perform(post("/api/pedidos").contentType(MediaType.APPLICATION_JSON)
                .content("{\"clienteId\":7,\"productoId\":1,\"cantidad\":2}"))
            .andExpect(status().isCreated());
        assertThat(leer("pedidoCreado-out-0")).contains("pedidoId");
        mvc.perform(post("/api/pedidos").contentType(MediaType.APPLICATION_JSON)
                .content("{\"clienteId\":7,\"productoId\":1,\"cantidad\":11}"))
            .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void confirmar_publica_en_el_topic() {
        var id = repo.save(new Pedido(7L, 1L, 2)).getId();
        pedidos.confirmarPedido(id);
        assertThat(leer("pedidos.confirmados")).contains("\"total\":150.00");
    }

    @Test
    void consume_las_reservas(CapturedOutput salida) {
        bridge.send("inventario.reservas", new StockReservadoEvent(5L));
        await().atMost(Duration.ofSeconds(30))
            .untilAsserted(() -> assertThat(salida).contains("Stock reservado para 5"));
    }

    @Test
    void la_saga_compensa(CapturedOutput salida) {
        var caro = repo.save(new Pedido(7L, 1L, 50)).getId();
        saga.ejecutar(caro);
        assertThat(salida).contains("Liberada reserva-" + caro);
        assertThat(repo.findById(caro).orElseThrow().getMotivoFallo()).isEqualTo("Pago rechazado");
        var enorme = repo.save(new Pedido(7L, 1L, 101)).getId();
        saga.ejecutar(enorme);
        assertThat(repo.findById(enorme).orElseThrow().getMotivoFallo())
            .isEqualTo("Sin stock disponible");
        var normal = repo.save(new Pedido(7L, 1L, 1)).getId();
        saga.ejecutar(normal);
        assertThat(repo.findById(normal).orElseThrow().getEstado()).isEqualTo("CONFIRMADO");
    }
}
