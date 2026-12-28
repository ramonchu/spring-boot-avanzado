// Apartado 16.4.3: Agregados y raíces de agregado
package com.empresa.ventas.dominio.modelo;

import java.util.ArrayList;
import java.util.List;

// Raíz de agregado: Pedido controla
// todas las modificaciones del agregado
public class Pedido {

    private final PedidoId id;
    private Estado estado;
    private final ClienteId clienteId;
    private final List<LineaPedido> lineas;
    private final List<DomainEvent> eventos;

    public void agregarLinea(
            ProductoId productoId,
            int cantidad,
            Money precioUnitario) {
        if (estado != Estado.BORRADOR) {
            throw new PedidoCerradoException(
                id);
        }
        if (cantidad <= 0) {
            throw new CantidadInvalidaException(
                cantidad);
        }
        lineas.add(new LineaPedido(
            productoId,
            cantidad,
            precioUnitario));
    }

    public void confirmar() {
        if (lineas.isEmpty()) {
            throw new PedidoVacioException(
                id);
        }
        if (estado != Estado.BORRADOR) {
            throw new EstadoInvalidoException(
                id, estado);
        }
        this.estado = Estado.CONFIRMADO;
        eventos.add(new PedidoConfirmado(
            id, calcularTotal()));
    }

    public Money calcularTotal() {
        return lineas.stream()
            .map(LineaPedido::subtotal)
            .reduce(Money.ZERO, Money::sumar);
    }

    public List<DomainEvent> pullEvents() {
        List<DomainEvent> copia =
            new ArrayList<>(eventos);
        eventos.clear();
        return copia;
    }

    // Añadido: el constructor, la reconstrucción desde la base de datos y las lecturas
    public Pedido(PedidoId id, ClienteId clienteId) {
        this(id, clienteId, Estado.BORRADOR, List.of());
    }

    private Pedido(PedidoId id, ClienteId clienteId, Estado estado, List<LineaPedido> lineas) {
        this.id = id;
        this.clienteId = clienteId;
        this.estado = estado;
        this.lineas = new ArrayList<>(lineas);
        this.eventos = new ArrayList<>();
    }

    public static Pedido reconstruir(PedidoId id, ClienteId clienteId, Estado estado,
            List<LineaPedido> lineas) {
        return new Pedido(id, clienteId, estado, lineas);
    }

    public PedidoId getId() {
        return id;
    }

    public ClienteId getClienteId() {
        return clienteId;
    }

    public Estado getEstado() {
        return estado;
    }

    public List<LineaPedido> getLineas() {
        return List.copyOf(lineas);
    }
}
