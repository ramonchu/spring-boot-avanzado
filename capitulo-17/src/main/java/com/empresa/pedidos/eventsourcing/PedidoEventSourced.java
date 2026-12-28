// Apartado 17.4.5: Reconstrucción de estado
package com.empresa.pedidos.eventsourcing;

import com.empresa.pedidos.dominio.DomainEvent;
import com.empresa.pedidos.dominio.Estado;
import com.empresa.pedidos.dominio.EstadoInvalidoException;
import com.empresa.pedidos.dominio.LineaAgregada;
import com.empresa.pedidos.dominio.LineaPedido;
import com.empresa.pedidos.dominio.Money;
import com.empresa.pedidos.dominio.PedidoConfirmado;
import com.empresa.pedidos.dominio.PedidoCreado;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PedidoEventSourced {

    private Long id;
    private Estado estado;
    private List<LineaPedido> lineas;
    private long version;

    // Constructor privado para
    // reconstrucción desde eventos
    private PedidoEventSourced() {
        this.lineas = new ArrayList<>();
        this.version = -1L;
    }

    // Método de fábrica que reconstruye
    // el agregado desde su historial
    public static PedidoEventSourced desde(
            List<DomainEvent> historial) {
        PedidoEventSourced pedido =
            new PedidoEventSourced();
        historial.forEach(pedido::apply);
        return pedido;
    }

    // Método de negocio: valida invariantes,
    // genera el evento y actualiza el estado.
    // Devuelve los nuevos eventos para que
    // el command handler los persista.
    // (A diferencia del Pedido del capítulo 16,
    // que acumula eventos en una lista interna
    // y los expone vía pullEvents(), aquí
    // los devolvemos directamente porque
    // el command handler es quien
    // controla el ciclo de escritura.)
    public List<DomainEvent> confirmar() {
        if (this.estado != Estado.BORRADOR) {
            throw new EstadoInvalidoException(
                id, estado);
        }
        DomainEvent ev = new PedidoConfirmado(
            id, calcularTotal(),
            LocalDateTime.now());
        apply(ev);
        return List.of(ev);
    }

    private Money calcularTotal() {
        return lineas.stream()
            .map(LineaPedido::subtotal)
            .reduce(Money.ZERO, Money::sumar);
    }

    public long getVersion() {
        return version;
    }

    // Aplica el evento sin generar
    // nuevos eventos. Sin private: también
    // la usa la carga con snapshot
    void apply(DomainEvent ev) {
        this.version++;
        switch (ev) {
            case PedidoCreado e -> {
                this.id = e.pedidoId();
                this.estado = Estado.BORRADOR;
            }
            case LineaAgregada e ->
                lineas.add(new LineaPedido(
                    e.productoId(),
                    e.cantidad(),
                    e.precio()));
            case PedidoConfirmado e ->
                this.estado =
                    Estado.CONFIRMADO;
            default ->
                throw new EventoDesconocido(
                    ev.getClass());
        }
    }
}
