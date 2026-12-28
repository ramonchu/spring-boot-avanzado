// Añadido: prueba de los apartados 19.3 y 19.6.
package com.empresa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.empresa.apache.ApacheApplication;
import com.empresa.consumidor.CobrarRequest;
import com.empresa.consumidor.ConsumidorApplication;
import com.empresa.consumidor.DisponibilidadEstimada;
import com.empresa.consumidor.InventarioHttpClient;
import com.empresa.consumidor.PagoClient;
import com.empresa.consumidor.PedidoClient;
import com.empresa.consumidor.PedidoResilienceService;
import com.empresa.consumidor.ReservaRequest;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.web.client.HttpServerErrorException;

class ClientesTest {

    static final ServicioDePrueba SERVICIO = new ServicioDePrueba(Map.of(
        "/api/inventario/1/stock", "{\"productoId\":1,\"disponible\":10,\"reservado\":0}",
        "/api/inventario/reservar", "{\"reservaId\":5}",
        "/api/inventario/1/reserva/5", "",
        "/api/pagos/cobrar", "{\"id\":\"p1\",\"pedidoId\":1,\"importe\":99.98}",
        "/api/pedidos?estado=CONFIRMADO", "[{\"id\":42,\"estado\":\"CONFIRMADO\"}]"));

    @AfterAll
    static void parar() {
        SERVICIO.servidor.stop(0);
    }

    static void direcciones(DynamicPropertyRegistry registro) {
        for (var s : List.of("inventario-service", "pagos-service", "pedidos-service")) {
            registro.add("spring.cloud.discovery.client.simple.instances." + s + "[0].uri",
                SERVICIO::url);
        }
    }

    @Nested
    @SpringBootTest(classes = ConsumidorApplication.class)
    class Consumidor {

        @DynamicPropertySource
        static void props(DynamicPropertyRegistry registro) {
            direcciones(registro);
        }

        @Autowired
        InventarioHttpClient inventario;
        @Autowired
        PagoClient pagos;
        @Autowired
        PedidoClient pedidos;
        @Autowired
        PedidoResilienceService resiliencia;

        @Test
        void clientes_http() {
            assertThat(inventario.consultarStock(1L).disponible()).isEqualTo(10);
            assertThat(inventario.reservar(new ReservaRequest(1L, 2)).reservaId()).isEqualTo(5);
            inventario.cancelarReserva(1L, 5L);
            assertThat(pagos.cobrar(new CobrarRequest(1L, new BigDecimal("99.98")), "a1").id())
                .isEqualTo("p1");
            assertThat(pedidos.listar("CONFIRMADO")).hasSize(1);
        }

        @Test
        void sin_respuesta_el_fallback() {
            assertThat(resiliencia.consultarStock(1L).disponible()).isEqualTo(10);
            assertThat(resiliencia.consultarStock(9L).estimacion())
                .isEqualTo(DisponibilidadEstimada.PROBABLE);
        }
    }

    @Nested
    @SpringBootTest(classes = ApacheApplication.class)
    class Apache {

        @DynamicPropertySource
        static void props(DynamicPropertyRegistry registro) {
            direcciones(registro);
        }

        @Autowired
        PedidoClient pedidos;

        @Test
        void un_503_no_se_repite() {
            int antes = SERVICIO.peticiones.get();
            assertThatThrownBy(() -> pedidos.obtener(1L))
                .isInstanceOf(HttpServerErrorException.ServiceUnavailable.class);
            assertThat(SERVICIO.peticiones.get() - antes).isEqualTo(1);
        }
    }
}
