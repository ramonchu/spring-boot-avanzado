// Añadido: prueba de los apartados 6.1.1, 6.1.2 y 6.3.1.
package com.ejemplo.formulario;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class FormularioTest {

    @Autowired
    MockMvc mvc;

    @Test
    void pide_el_formulario_y_acepta_al_usuario_en_memoria() throws Exception {
        mvc.perform(get("/perfil").accept(MediaType.TEXT_HTML))
            .andExpect(status().is3xxRedirection());
        mvc.perform(get("/public/x")).andExpect(status().isNotFound());
        var sesion = (MockHttpSession) mvc.perform(
                formLogin().user("admin").password("s3cret"))
            .andExpect(authenticated().withRoles("ADMIN"))
            .andReturn().getRequest().getSession();
        mvc.perform(get("/perfil").session(sesion)).andExpect(
            content().string("Usuario: admin, roles: [ROLE_ADMIN]"));
    }
}
