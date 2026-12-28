// Añadido: prueba de los apartados 17.3 a 17.6.
package com.empresa.pedidos;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.empresa.pedidos.comandos.ConfirmarPedidoCommand;
import com.empresa.pedidos.comandos.PedidoCommandHandler;
import com.empresa.pedidos.consultas.ListarPedidosQuery;
import com.empresa.pedidos.consultas.ObtenerPedidoQuery;
import com.empresa.pedidos.consultas.PedidoQueryHandler;
import com.empresa.pedidos.consultas.PedidoResumenDto;
import com.empresa.pedidos.dominio.EstadoInvalidoException;
import com.empresa.pedidos.dominio.LineaAgregada;
import com.empresa.pedidos.dominio.Money;
import com.empresa.pedidos.dominio.PedidoConfirmado;
import com.empresa.pedidos.dominio.PedidoCreado;
import com.empresa.pedidos.eventsourcing.ConcurrencyException;
import com.empresa.pedidos.eventsourcing.EventStore;
import com.empresa.pedidos.eventsourcing.PedidoCargador;
import com.empresa.pedidos.eventsourcing.PedidoCommandHandlerES;
import com.empresa.pedidos.eventsourcing.Snapshot;
import com.empresa.pedidos.eventsourcing.SnapshotService;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.support.TransactionTemplate;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
@ExtendWith(OutputCaptureExtension.class)
class CqrsIT {

    @Container
    @ServiceConnection
    static final PostgreSQLContainer<?> PG = new PostgreSQLContainer<>("postgres:16-alpine");

    @Autowired
    MockMvc mvc;
    @Autowired
    PedidoCommandHandler comandos;
    @Autowired
    PedidoQueryHandler consultas;
    @Autowired
    PedidoCommandHandlerES comandosES;
    @Autowired
    EventStore store;
    @Autowired
    SnapshotService snapshots;
    @Autowired
    PedidoCargador cargador;
    @Autowired
    ApplicationEventPublisher publisher;
    @Autowired
    TransactionTemplate tx;

    // El pedido, con una línea del importe indicado
    void crearConEventos(Long id, String importe) {
        var creado = new PedidoCreado(id, 7L);
        tx.executeWithoutResult(e -> {
            store.guardar(id.toString(), "Pedido", -1, List.of(creado,
                new LineaAgregada(id, 1L, 2, Money.euros(new BigDecimal(importe)))));
            publisher.publishEvent(creado);
        });
    }

    @Test
    void el_comando_actualiza_el_modelo_de_lectura() throws Exception {
        var uri = mvc.perform(post("/api/pedidos").contentType(MediaType.APPLICATION_JSON)
                .content("{\"clienteId\":7}"))
            .andExpect(status().isCreated())
            .andReturn().getResponse().getHeader("Location");
        var id = Long.valueOf(uri.substring(uri.lastIndexOf('/') + 1));
        assertThat(consultas.handle(new ObtenerPedidoQuery(id)).getEstado()).isEqualTo("BORRADOR");

        comandos.handle(new ConfirmarPedidoCommand(id, "op-1"));
        var pagina = consultas.handle(new ListarPedidosQuery("CONFIRMADO",
            LocalDateTime.now().minusHours(1), LocalDateTime.now().plusHours(1),
            PageRequest.of(0, 10)));
        assertThat(pagina).extracting(PedidoResumenDto::getId).contains(id);
        assertThat(consultas.handle(new ListarPedidosQuery(null, LocalDateTime.now().minusHours(1),
            LocalDateTime.now().plusHours(1), PageRequest.of(0, 10)))).isNotEmpty();
    }

    @Test
    void el_estado_sale_de_los_eventos(CapturedOutput salida) {
        crearConEventos(1000L, "49.99");
        comandosES.handle(new ConfirmarPedidoCommand(1000L, "op-1"));

        assertThat(store.cargar("1000")).hasSize(3).last()
            .isInstanceOfSatisfying(PedidoConfirmado.class,
                e -> assertThat(e.total().importe()).isEqualByComparingTo("99.98"));
        assertThat(consultas.handle(new ObtenerPedidoQuery(1000L)).getTotal())
            .isEqualByComparingTo("99.98");
        assertThat(salida).contains("Pago del pedido 1000 aceptado");
        assertThatThrownBy(() -> comandosES.handle(new ConfirmarPedidoCommand(1000L, "op-1")))
            .isInstanceOf(EstadoInvalidoException.class);
        assertThatThrownBy(() -> store.guardar("1000", "Pedido", 0, List.of()))
            .isInstanceOf(ConcurrencyException.class);
    }

    @Test
    void la_saga_compensa_un_pago_rechazado(CapturedOutput salida) {
        crearConEventos(1001L, "900");
        comandosES.handle(new ConfirmarPedidoCommand(1001L, "op-1"));
        assertThat(salida).contains("Stock reservado para el pedido 1001",
            "Stock liberado del pedido 1001", "Pedido 1001 cancelado: Pago rechazado");
    }

    @Test
    void snapshot_mas_los_eventos_posteriores() {
        crearConEventos(1002L, "1");
        tx.executeWithoutResult(e -> store.guardar("1002", "Pedido", 1,
            Collections.nCopies(60, new LineaAgregada(1002L, 2L, 1, Money.euros(BigDecimal.ONE)))));
        var pedido = cargador.cargar("1002");
        snapshots.crearSiNecesario("1002", pedido, pedido.getVersion());
        assertThat(snapshots.cargar("1002")).get().extracting(Snapshot::getVersion).isEqualTo(61L);

        comandosES.handle(new ConfirmarPedidoCommand(1002L, "op-1"));
        var recargado = cargador.cargar("1002");
        assertThat(recargado.getVersion()).isEqualTo(62);
        assertThatThrownBy(recargado::confirmar).isInstanceOf(EstadoInvalidoException.class);
    }
}
