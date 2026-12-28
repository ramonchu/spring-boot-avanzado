// Añadido: prueba del apartado 6.5.1.
package com.ejemplo.jwt;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@ActiveProfiles("jwt")
@AutoConfigureMockMvc
class JwtTest {

    @Autowired
    MockMvc mvc;
    @MockitoBean
    JwtDecoder decoder;

    @Test
    void los_roles_salen_del_token() throws Exception {
        when(decoder.decode("token")).thenReturn(Jwt.withTokenValue("token")
            .header("alg", "RS256").subject("ana").claim("roles", List.of("ADMIN")).build());
        mvc.perform(get("/autoridades")).andExpect(status().isUnauthorized());
        mvc.perform(get("/autoridades").header("Authorization", "Bearer token"))
            .andExpect(content().json("[\"ROLE_ADMIN\"]"));
    }
}
