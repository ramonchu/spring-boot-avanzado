// Apartado 19.7.1: Spring Cloud Contract
// El test que hereda de esta clase lo genera el plugin en target/generated-test-sources.
package com.empresa.pedidos;

import io.restassured.module.mockmvc.RestAssuredMockMvc;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.context.WebApplicationContext;

// Base del test: configura el contexto
@SpringBootTest
public abstract class ContractVerifierBase {

    @Autowired
    private WebApplicationContext context;

    @BeforeEach
    public void setup() {
        RestAssuredMockMvc
            .webAppContextSetup(context);
    }
}
