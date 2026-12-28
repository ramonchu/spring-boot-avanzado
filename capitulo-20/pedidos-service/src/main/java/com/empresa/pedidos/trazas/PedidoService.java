// Apartado 20.9.3: Trazas distribuidas con Micrometer Tracing
package com.empresa.pedidos.trazas;

import com.empresa.pedidos.Pedido;
import com.empresa.pedidos.PedidoDto;
import com.empresa.pedidos.PedidoNoEncontrado;
import com.empresa.pedidos.PedidoRepository;
import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final Tracer tracer;
    private final PedidoRepository repo;

    public PedidoDto obtener(Long id) {
        Span span = tracer.nextSpan()
            .name("pedido.obtener")
            .tag("pedido.id",
                id.toString())
            .start();
        try (Tracer.SpanInScope ws =
                tracer.withSpan(span)) {
            return repo.buscarPorId(id)
                .map(this::toDto)
                .orElseThrow(() ->
                    new PedidoNoEncontrado(
                        id));
        } finally {
            span.end();
        }
    }

    // Añadido
    private PedidoDto toDto(Pedido p) {
        return new PedidoDto(p.getId(), p.getEstado());
    }
}
