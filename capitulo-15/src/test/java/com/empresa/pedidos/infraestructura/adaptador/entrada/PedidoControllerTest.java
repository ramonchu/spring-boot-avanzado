// Apartado 15.5.3: Tests de integración con adaptadores
package com.empresa.pedidos.infraestructura.adaptador.entrada;

import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.empresa.pedidos.dominio.puerto.entrada.ConfirmarPedidoUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(PedidoController.class)
class PedidoControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private ConfirmarPedidoUseCase useCase;

    @Test
    void confirmar_devuelve_204() throws Exception {
        mvc.perform(
            post("/api/pedidos/1/confirmar"))
            .andExpect(status().isNoContent());

        verify(useCase).confirmar(1L);
    }
}
