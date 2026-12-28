// Añadido: la clase base del test que genera Spring Cloud Contract.
package com.empresa.productos;

import io.restassured.module.mockmvc.RestAssuredMockMvc;
import org.junit.jupiter.api.BeforeEach;

public abstract class ContratoBase {

    @BeforeEach
    void preparar() {
        RestAssuredMockMvc.standaloneSetup(new ProductoController(new ProductoService()));
    }
}
