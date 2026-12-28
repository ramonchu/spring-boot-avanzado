// Apartado 20.9.5: Métricas y dashboards
package com.empresa.pedidos;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Component;

@Component
public class PedidoMetrics {

    private final Counter pedidosConfirmados;
    private final Counter pedidosFallidos;
    private final Timer tiempoConfirmacion;
    private final Gauge pedidosPendientes;

    public PedidoMetrics(
            MeterRegistry registry,
            PedidoRepository repo) {
        pedidosConfirmados = Counter
            .builder("pedidos.confirmados")
            .description(
                "Pedidos confirmados")
            .register(registry);

        pedidosFallidos = Counter
            .builder("pedidos.fallidos")
            .tag("motivo", "desconocido")
            .register(registry);

        tiempoConfirmacion = Timer
            .builder("pedidos.tiempo"
                + ".confirmacion")
            .publishPercentiles(
                0.5, 0.95, 0.99)
            .register(registry);

        pedidosPendientes = Gauge
            .builder(
                "pedidos.pendientes",
                repo,
                r -> r
                    .countByEstado(
                        "BORRADOR"))
            .register(registry);
    }

    public void confirmar(
            Runnable operacion) {
        try {
            tiempoConfirmacion.record(
                operacion);
            pedidosConfirmados.increment();
        } catch (Exception e) {
            pedidosFallidos.increment();
            throw e;
        }
    }
}
