// Añadido: prueba de los apartados 11.4 a 11.6.
package com.example.orders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import com.example.orders.event.OrderEvent;
import com.example.orders.pago.Payment;
import com.example.orders.pago.PaymentConJitterService;
import com.example.orders.pago.PaymentException;
import com.example.orders.pago.PaymentGateway;
import com.example.orders.pago.PaymentService;
import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.test.utils.KafkaTestUtils;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.ConfluentKafkaContainer;

@SpringBootTest(properties = "spring.kafka.consumer.auto-offset-reset=earliest")
@Testcontainers
@ExtendWith(OutputCaptureExtension.class)
class KafkaIT {

    @Container
    @ServiceConnection
    static final ConfluentKafkaContainer KAFKA =
        new ConfluentKafkaContainer("confluentinc/cp-kafka:7.5.0");

    @Autowired
    KafkaOrderProducer productor;
    @Autowired
    ProductorConResultado conResultado;
    @Autowired
    ConsumerFactory<String, OrderEvent> consumidores;
    @Autowired
    PaymentService pagos;
    @Autowired
    PaymentConJitterService pagosConJitter;
    @MockitoBean
    PaymentGateway pasarela;

    @Test
    void enviar_y_recibir(CapturedOutput salida) {
        productor.send(new OrderEvent(42L, "Ana", 120, "m-42"));
        espera(salida, "Orden 42");
        espera(salida, "Facturada la orden 42");
    }

    @Test
    void el_repetido_se_ignora(CapturedOutput salida) {
        conResultado.send(new OrderEvent(7L, "Ana", 120, "m-7"));
        conResultado.send(new OrderEvent(7L, "Ana", 120, "m-7"));
        espera(salida, "Mensaje m-7 ya procesado, ignorando");
        assertThat(salida.getOut().split("Facturada la orden 7")).hasSize(2);
    }

    @Test
    void tras_los_reintentos_va_al_topic_dlt() {
        productor.send(new OrderEvent(13L, "Ana", -1, "m-13"));
        try (var dlt = consumidores.createConsumer("prueba", null)) {
            dlt.subscribe(List.of("orders-dlt"));
            var mensaje = KafkaTestUtils.getSingleRecord(dlt, "orders-dlt", Duration.ofSeconds(30));
            assertThat(mensaje.value().orderId()).isEqualTo(13);
        }
    }

    @Test
    void reintentos_y_recuperacion(CapturedOutput salida) {
        doThrow(new PaymentException()).when(pasarela).process(any());
        var pago = new Payment(5L, 10);
        pagos.charge(pago);
        verify(pasarela, times(3)).process(pago);
        assertThat(salida).contains("Fallo: 5");
    }

    @Test
    void reintentos_con_jitter() {
        doThrow(new PaymentException()).doNothing().when(pasarela).process(any());
        var pago = new Payment(6L, 10);
        pagosConJitter.charge(pago);
        verify(pasarela, times(2)).process(pago);
    }

    static void espera(CapturedOutput salida, String texto) {
        await().atMost(Duration.ofSeconds(30))
            .untilAsserted(() -> assertThat(salida).contains(texto));
    }
}
