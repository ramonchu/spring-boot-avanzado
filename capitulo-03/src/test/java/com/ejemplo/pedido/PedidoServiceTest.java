// Apartado 3.1: El problema que resuelve la inversión de control
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.pedido;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ejemplo.notificacion.NotificacionService;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class PedidoServiceTest {

    // --- Del libro, 3.1
    // Test unitario sin necesidad de contenedor
    @Test
    void confirmarPedidoActualizaEstado() {
        PedidoRepository repoMock =
            mock(PedidoRepository.class);
        NotificacionService notifMock =
            mock(NotificacionService.class);

        PedidoService servicio =
            new PedidoService(repoMock, notifMock);
    // --- Fin
        // Añadido: el resto del test
        when(repoMock.findById(1L)).thenReturn(Optional.of(new Pedido(1L)));

        servicio.confirmar(1L);

        assertThat(repoMock.findById(1L).orElseThrow().getEstado()).isEqualTo("CONFIRMADO");
        verify(notifMock).notificarTodos("Pedido 1 confirmado");
    }
}
