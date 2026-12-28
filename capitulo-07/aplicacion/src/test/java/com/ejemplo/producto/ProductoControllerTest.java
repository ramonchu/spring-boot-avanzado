// Apartado 7.3.1: @WebMvcTest para controladores
package com.ejemplo.producto;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ProductoController.class)
class ProductoControllerTest {
    @Autowired MockMvc mockMvc;
    @MockitoBean ProductoService service;

    @Test
    void should_returnProducto()
            throws Exception {
        when(service.buscar(1L)).thenReturn(
            Optional.of(new Producto(
                1L, "Teclado", 49.99)));
        mockMvc.perform(
                get("/api/productos/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nombre")
                .value("Teclado"));
    }
}
