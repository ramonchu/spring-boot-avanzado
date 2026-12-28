// Apartado 15.5.2: Tests unitarios del dominio
package com.empresa.pedidos.dominio.servicio;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.empresa.pedidos.dominio.modelo.Pedido;
import com.empresa.pedidos.dominio.modelo.PedidoTest;
import com.empresa.pedidos.dominio.puerto.entrada.ConfirmarPedidoUseCase;
import com.empresa.pedidos.dominio.puerto.salida.NotificacionService;
import com.empresa.pedidos.dominio.puerto.salida.PedidoRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PedidoApplicationServiceTest {

    private PedidoRepository repoMock;
    private NotificacionService notifMock;
    private ConfirmarPedidoUseCase service;

    @BeforeEach
    void setUp() {
        repoMock =
            mock(PedidoRepository.class);
        notifMock =
            mock(NotificacionService.class);
        service = new PedidoApplicationService(
            repoMock, notifMock);
    }

    @Test
    void confirmar_guarda_y_notifica() {
        Pedido pedido = new Pedido(1L, List.of(
            PedidoTest.lineaEjemplo()));
        when(repoMock.buscarPorId(1L))
            .thenReturn(Optional.of(pedido));
        when(repoMock.guardar(pedido))
            .thenReturn(pedido);

        service.confirmar(1L);

        verify(repoMock).guardar(pedido);
        verify(notifMock)
            .notificarConfirmacion(pedido);
    }
}
