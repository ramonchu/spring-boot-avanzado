// Apartado 4.10.2: Publicación de eventos de dominio
package com.ejemplo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.domain.AbstractAggregateRoot;

@Entity
@Table(name = "pedidos")
public class Pedido
    extends AbstractAggregateRoot<Pedido> {
    @Id @GeneratedValue
    private Long id;
    private EstadoPedido estado;

    public void confirmar() {
        this.estado =
            EstadoPedido.CONFIRMADO;
        registerEvent(
            new PedidoConfirmadoEvent(id));
    }

    // Añadido: las relaciones que usan las consultas del capítulo
    @ManyToOne(fetch = FetchType.LAZY)
    private Cliente cliente;
    private BigDecimal total;
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<LineaPedido> lineas = new ArrayList<>();

    protected Pedido() {
    }

    public Pedido(Cliente cliente, BigDecimal total) {
        this.cliente = cliente;
        this.total = total;
        this.estado = EstadoPedido.PENDIENTE;
    }

    public void agregarLinea(Producto producto, int cantidad) {
        lineas.add(new LineaPedido(this, producto, cantidad));
    }

    public Long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public List<LineaPedido> getLineas() {
        return lineas;
    }
}
