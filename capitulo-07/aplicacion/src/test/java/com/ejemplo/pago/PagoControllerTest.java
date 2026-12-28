// Apartado 7.4.1: @MockitoBean y @MockitoSpyBean
package com.ejemplo.pago;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(PagoController.class)
@Import(AuditoriaService.class)
class PagoControllerTest {
    @MockitoBean PagoService pagoService;
    @MockitoSpyBean AuditoriaService auditoria;
    @Autowired MockMvc mockMvc;

    @Test
    void should_auditPayment()
            throws Exception {
        when(pagoService.procesar(any()))
            .thenReturn(
                new Pago("OK", 100.0));
        mockMvc.perform(post("/api/pagos")
            .contentType(APPLICATION_JSON)
            .content("{\"importe\":100}"))
            .andExpect(status().isOk());
        verify(auditoria)
            .registrar(any(Pago.class));
    }
}
