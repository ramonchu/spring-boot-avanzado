// Añadido: prueba de los apartados 6.3.2, 6.4 y 6.6.3.
package com.ejemplo.basededatos;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.ejemplo.auditoria.SecurityAuditListener;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.context.annotation.Import;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@Import(SecurityAuditListener.class)
@ExtendWith(OutputCaptureExtension.class)
class BaseDeDatosTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    PedidoService pedidos;

    @Test
    void roles_por_ruta() throws Exception {
        mvc.perform(get("/info")).andExpect(status().isOk());
        mvc.perform(get("/api/datos").with(httpBasic("ana", "clave"))).andExpect(status().isOk());
        mvc.perform(get("/admin/panel").with(httpBasic("ana", "clave")))
            .andExpect(status().isForbidden());
        mvc.perform(get("/admin/panel").with(httpBasic("admin", "clave")))
            .andExpect(status().isOk());
    }

    @Test
    @WithUserDetails("ana")
    void seguridad_de_metodo() {
        var ana = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        assertThat(pedidos.misPedidos(ana.getId())).isEmpty();
        assertThatThrownBy(() -> pedidos.misPedidos(ana.getId() + 1))
            .isInstanceOf(AccessDeniedException.class);
        assertThatThrownBy(() -> pedidos.eliminarPedido(1L))
            .isInstanceOf(AccessDeniedException.class);
    }

    @Test
    void la_auditoria_registra_los_tres_casos(CapturedOutput salida) throws Exception {
        mvc.perform(get("/api/datos").with(httpBasic("ana", "mala")))
            .andExpect(status().isUnauthorized());
        mvc.perform(get("/admin/panel").with(httpBasic("ana", "clave")));
        assertThat(salida).contains("AUTH_FAILURE usuario=ana", "ip=127.0.0.1")
            .contains("AUTH_SUCCESS usuario=ana")
            .contains("ACCESS_DENIED usuario=ana recurso=/admin/panel");
    }
}
