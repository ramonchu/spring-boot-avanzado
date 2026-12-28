// Añadido: prueba del apartado 6.5.3.
package com.ejemplo.oauth2login;

import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = {"GOOGLE_CLIENT_ID=id-de-prueba", "GOOGLE_SECRET=secreto"})
@ActiveProfiles("oauth2login")
@AutoConfigureMockMvc
class OAuth2LoginTest {

    @Autowired
    MockMvc mvc;

    @Test
    void lleva_a_google() throws Exception {
        mvc.perform(get("/oauth2/authorization/google")).andExpect(header().string("Location",
            startsWith("https://accounts.google.com/o/oauth2/v2/auth?response_type=code"
                + "&client_id=id-de-prueba&scope=openid%20profile%20email")));
    }
}
