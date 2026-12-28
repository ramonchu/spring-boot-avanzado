// Añadido: prueba de los apartados 3.2 a 3.9.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.ejemplo.ambito.TenantScope;
import com.ejemplo.antipatron.ServiceLocator;
import com.ejemplo.ciclo.LogPostProcessor;
import com.ejemplo.concurrencia.ContadorService;
import com.ejemplo.informe.InformeService;
import com.ejemplo.notificacion.EmailNotificador;
import com.ejemplo.notificacion.Notificador;
import com.ejemplo.notificacion.Sms;
import com.ejemplo.notificacion.SmsNotificador;
import com.ejemplo.pedido.Pedido;
import com.ejemplo.pedido.PedidoRepository;
import com.ejemplo.registro.Auditor;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@ExtendWith(OutputCaptureExtension.class)
class ContenedorTest {

    @Autowired
    ApplicationContext ctx;
    @Autowired
    TestRestTemplate http;
    @Autowired
    Notificador porDefecto;
    @Autowired
    @Sms
    Notificador sms;

    @Test
    void anotaciones_y_registro_programatico() {
        assertThat(ctx.getBean(Auditor.class).entradas()).containsExactly("sistema: Inicio");
        assertThat(ctx.getBean(InformeService.class).puedeExportar()).isFalse();
        assertThat(porDefecto).isInstanceOf(EmailNotificador.class);
        assertThat(sms).isInstanceOf(SmsNotificador.class);
    }

    @Test
    void cada_peticion_tiene_su_auditoria() {
        assertThat(http.getForObject("/auditoria?evento=a", String.class)).isEqualTo("[\"a\"]");
        assertThat(http.getForObject("/auditoria?evento=b", String.class)).isEqualTo("[\"b\"]");
    }

    @Test
    void el_ambito_tenant_guarda_una_instancia_por_hilo() throws Exception {
        var scope = new TenantScope();
        Object uno = scope.get("x", Object::new);
        assertThat(scope.get("x", Object::new)).isSameAs(uno);
        var otro = CompletableFuture.supplyAsync(() -> scope.get("x", Object::new)).get();
        assertThat(otro).isNotSameAs(uno);
        scope.limpiar();
        assertThat(scope.get("x", Object::new)).isNotSameAs(uno);
    }

    @Test
    void el_post_procesador_ve_los_servicios(CapturedOutput salida) {
        try (var otro = new AnnotationConfigApplicationContext()) {
            otro.register(LogPostProcessor.class, ContadorService.class);
            otro.refresh();
        }
        assertThat(salida).contains("Init: contadorService");
    }

    @Test
    void el_service_locator_esconde_la_dependencia() {
        var servicio = new com.ejemplo.antipatron.PedidoService();
        assertThatThrownBy(() -> servicio.confirmar(1L)).isInstanceOf(NullPointerException.class);
        ServiceLocator.registrar(PedidoRepository.class, id -> Optional.of(new Pedido(id)));
        assertThat(servicio.confirmar(1L).getId()).isEqualTo(1L);
    }
}
