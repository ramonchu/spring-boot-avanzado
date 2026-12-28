// Añadido: el texto lo da por hecho
package com.empresa.pedidos.infraestructura.persistencia;

import com.empresa.pedidos.dominio.modelo.Estado;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class PedidoEntity {

    @Embeddable
    public record LineaEmbeddable(String producto, BigDecimal precio, String moneda, int cantidad) {
    }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private Estado estado;
    @ElementCollection(fetch = FetchType.EAGER)
    private List<LineaEmbeddable> lineas = new ArrayList<>();

    protected PedidoEntity() {
    }

    public PedidoEntity(Long id, Estado estado, List<LineaEmbeddable> lineas) {
        this.id = id;
        this.estado = estado;
        this.lineas = new ArrayList<>(lineas);
    }

    public Long getId() {
        return id;
    }

    public Estado getEstado() {
        return estado;
    }

    public List<LineaEmbeddable> getLineas() {
        return lineas;
    }
}
