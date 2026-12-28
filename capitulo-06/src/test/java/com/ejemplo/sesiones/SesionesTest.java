// Añadido: prueba de los apartados 6.3.3 y 6.6.4.
package com.ejemplo.sesiones;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = {"spring.security.user.name=ana",
    "spring.security.user.password=clave"})
@AutoConfigureMockMvc
class SesionesTest {

    @Autowired
    MockMvc mvc;

    @Test
    void la_api_no_crea_sesion() throws Exception {
        var r = mvc.perform(get("/api/datos").with(httpBasic("ana", "clave")))
            .andExpect(status().isOk()).andReturn();
        assertThat(r.getRequest().getSession(false)).isNull();
    }

    @Test
    void solo_una_sesion_por_usuario() throws Exception {
        var primera = (MockHttpSession) mvc.perform(formLogin().user("ana").password("clave"))
            .andReturn().getRequest().getSession();
        mvc.perform(get("/datos").session(primera)).andExpect(status().isOk());
        mvc.perform(formLogin().user("ana").password("clave"));
        mvc.perform(get("/datos").session(primera)).andExpect(content().string(
            containsString("This session has been expired")));
    }
}
