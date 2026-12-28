// Añadido: el texto lo da por hecho
package com.empresa.ventas.infraestructura.adaptador;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pedidos")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class PedidoEntity {

    @Embeddable
    public record Linea(Long productoId, int cantidad, BigDecimal precio, String moneda) {
    }

    @Id
    private Long id;
    private Long clienteId;
    private String estado;
    private LocalDateTime fechaCreacion;
    @ElementCollection
    private List<Linea> lineas = new ArrayList<>();
}
