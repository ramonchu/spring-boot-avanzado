// Añadido: el recorrido completo, con los adaptadores reales.
package com.empresa.pedidos;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.empresa.pedidos.dominio.modelo.Estado;
import com.empresa.pedidos.dominio.puerto.salida.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class AplicacionTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    PedidoRepository repo;
    @MockitoBean
    JavaMailSender correo;

    @Test
    void confirmar_el_pedido_de_ejemplo() throws Exception {
        mvc.perform(post("/api/pedidos/1/confirmar")).andExpect(status().isNoContent());
        var pedido = repo.buscarPorId(1L).orElseThrow();
        assertThat(pedido.getEstado()).isEqualTo(Estado.CONFIRMADO);
        assertThat(pedido.calcularTotal().importe()).isEqualByComparingTo("99.98");
        verify(correo).send(any(SimpleMailMessage.class));
    }
}
