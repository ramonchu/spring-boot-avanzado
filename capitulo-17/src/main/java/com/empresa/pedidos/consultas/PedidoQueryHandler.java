// Apartado 17.3.2: Modelo de consultas y proyecciones
package com.empresa.pedidos.consultas;

import com.empresa.pedidos.dominio.PedidoNoEncontrado;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class PedidoQueryHandler {

    private final PedidoResumenRepository
        resumenRepo;

    public Page<PedidoResumenDto> handle(
            ListarPedidosQuery query) {
        return resumenRepo
            .findByEstadoAndFecha(
                query.estado(),
                query.desde(),
                query.hasta(),
                query.pageable());
    }

    public PedidoDetalleDto handle(
            ObtenerPedidoQuery query) {
        return resumenRepo
            .findDetalleById(query.id())
            .orElseThrow(() ->
                new PedidoNoEncontrado(
                    query.id()));
    }
}
