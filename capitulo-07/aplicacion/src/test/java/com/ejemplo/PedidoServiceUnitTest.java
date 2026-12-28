// Apartado 7.4.2: Mockito en profundidad
package com.ejemplo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PedidoServiceUnitTest {
    @Mock PedidoRepository repo;
    @InjectMocks PedidoService service;
    @Captor ArgumentCaptor<Pedido> captor;

    @Test
    void should_savePedido_withEstado() {
        given(repo.save(any())).willReturn(
            new Pedido(1L, "CLI-001",
                "PENDIENTE"));
        service.crear("CLI-001");
        then(repo).should()
            .save(captor.capture());
        assertThat(captor.getValue()
            .getEstado())
            .isEqualTo("PENDIENTE");
    }
}
