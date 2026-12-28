// Añadido: prueba de los apartados 10.7 y 10.8.
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class SpaTest {

    @Autowired
    MockMvc mvc;

    @Test
    void las_rutas_de_react_llegan_a_index() throws Exception {
        for (var ruta : List.of("/login", "/productos/42")) {
            mvc.perform(get(ruta)).andExpect(forwardedUrl("/index.html"));
        }
        mvc.perform(get("/api/productos")).andExpect(status().isUnauthorized());
    }

    @Test
    void cache_y_csp() throws Exception {
        var assets = new PathMatchingResourcePatternResolver()
            .getResources("classpath:/static/assets/*.js");
        mvc.perform(get("/assets/" + assets[0].getFilename()))
            .andExpect(header().string("Cache-Control", "max-age=31536000, public, immutable"));
        mvc.perform(get("/index.html"))
            .andExpect(header().string("Cache-Control", "no-cache, must-revalidate"))
            .andExpect(header().string("Content-Security-Policy",
                containsString("default-src 'self'")));
    }

    @Test
    void la_cookie_del_token_sin_sesion() throws Exception {
        mvc.perform(get("/api/csrf")).andExpect(status().isNoContent())
            .andExpect(cookie().exists("XSRF-TOKEN"));
    }

    @Test
    void csrf_con_el_valor_de_la_cookie() throws Exception {
        var ana = user("ana");
        var cookie = mvc.perform(get("/api/productos").with(ana)).andReturn()
            .getResponse().getCookie("XSRF-TOKEN");
        assertThat(cookie.isHttpOnly()).isFalse();
        var json = "{\"nombre\":\"Silla\",\"precio\":199.99}";
        mvc.perform(post("/api/productos").with(ana).cookie(cookie)
                .contentType(MediaType.APPLICATION_JSON).content(json))
            .andExpect(status().isForbidden());
        mvc.perform(post("/api/productos").with(ana).cookie(cookie)
                .header("X-XSRF-TOKEN", cookie.getValue())
                .contentType(MediaType.APPLICATION_JSON).content(json))
            .andExpect(status().isCreated());
    }
}
