// Añadido: prueba del apartado 10.9.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;

import com.ejemplo.eventos.Evento;
import com.ejemplo.eventos.SseService;
import com.ejemplo.productos.Producto;
import com.ejemplo.productos.ProductoController;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter.SseEventBuilder;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;
import org.springframework.web.socket.sockjs.client.SockJsClient;
import org.springframework.web.socket.sockjs.client.WebSocketTransport;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TiempoRealTest {

    @LocalServerPort
    int puerto;
    @Autowired
    ProductoController productos;
    @Autowired
    SseService sse;

    static final Authentication ANA =
        new TestingAuthenticationToken("ana", null, "ROLE_USER");

    @Test
    void stomp_recibe_los_productos_nuevos() throws Exception {
        var cliente = new WebSocketStompClient(new SockJsClient(
            List.of(new WebSocketTransport(new StandardWebSocketClient()))));
        cliente.setMessageConverter(new MappingJackson2MessageConverter());
        var sesion = cliente.connectAsync("http://localhost:" + puerto + "/ws",
            new StompSessionHandlerAdapter() { }).get(10, TimeUnit.SECONDS);
        var recibido = new CompletableFuture<Evento>();
        sesion.subscribe("/topic/productos", new StompFrameHandler() {
            @Override
            public java.lang.reflect.Type getPayloadType(StompHeaders headers) {
                return Evento.class;
            }

            @Override
            public void handleFrame(StompHeaders headers, Object cuerpo) {
                recibido.complete((Evento) cuerpo);
            }
        });
        // La suscripción es asíncrona: se repite hasta que llega
        for (int i = 0; i < 50 && !recibido.isDone(); i++) {
            productos.crear(new Producto("Mesa", BigDecimal.TEN), ANA);
            Thread.sleep(100);
        }
        assertThat(recibido.get(1, TimeUnit.SECONDS).mensaje()).isEqualTo("Producto creado: Mesa");
        sesion.disconnect();
    }

    @Test
    void sse_envia_el_evento_a_su_usuario() throws Exception {
        var enviados = new ArrayList<Object>();
        sse.registrar("ana", new SseEmitter() {
            @Override
            public void send(SseEventBuilder evento) {
                evento.build().forEach(d -> enviados.add(d.getData()));
            }
        });
        productos.crear(new Producto("Silla", BigDecimal.TEN), ANA);
        assertThat(enviados).anyMatch(Evento.class::isInstance);
    }
}
