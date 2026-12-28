// Apartado 15.4.3: El dominio sin dependencias de Spring
package com.empresa.pedidos.dominio.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {

    private final Long id;
    private Estado estado;
    private final List<LineaPedido> lineas;

    public Pedido(Long id,
                  List<LineaPedido> lineas) {
        this.id = id;
        this.lineas =
            new ArrayList<>(lineas);
        this.estado = Estado.BORRADOR;
    }

    // Rehace un pedido ya guardado:
    // lo usa el adaptador JPA
    public static Pedido reconstruir(
            Long id, Estado estado,
            List<LineaPedido> lineas) {
        Pedido pedido =
            new Pedido(id, lineas);
        pedido.estado = estado;
        return pedido;
    }

    public void confirmar() {
        if (estado != Estado.BORRADOR) {
            throw new EstadoInvalidoException(
                "Solo se puede confirmar "
                + "un pedido en borrador");
        }
        this.estado = Estado.CONFIRMADO;
    }

    public Money calcularTotal() {
        return lineas.stream()
            .map(LineaPedido::subtotal)
            .reduce(Money.ZERO, Money::sumar);
    }

    public Long getId()    { return id; }
    public Estado getEstado() { return estado; }
    public List<LineaPedido> getLineas() {
        return Collections
            .unmodifiableList(lineas);
    }
}
