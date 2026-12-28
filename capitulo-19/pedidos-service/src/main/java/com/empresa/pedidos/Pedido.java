// Añadido: un pedido de una sola línea, a 75 euros la unidad.
package com.empresa.pedidos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pedidos")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Pedido {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long clienteId;
    private Long productoId;
    private int cantidad;
    private BigDecimal total;
    private String estado = "BORRADOR";
    private String motivoFallo;

    public Pedido(Long clienteId, Long productoId, int cantidad) {
        this.clienteId = clienteId;
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.total = new BigDecimal("75.00").multiply(BigDecimal.valueOf(cantidad));
    }

    public void confirmar() {
        estado = "CONFIRMADO";
    }

    public void marcarFallido(String motivo) {
        estado = "FALLIDO";
        motivoFallo = motivo;
    }

    public BigDecimal calcularTotal() {
        return total;
    }

    public List<LineaPedido> getLineas() {
        return List.of(new LineaPedido(productoId, cantidad));
    }
}
