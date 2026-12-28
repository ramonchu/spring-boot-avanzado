// Apartado 16.4.2: Antipatrón: el modelo anémico
package com.empresa.anemico;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;

// Antipatrón: modelo anémico
// La entidad es solo un contenedor de datos
@Entity
public class Pedido {
    @Id private Long id;
    private String estado;
    private BigDecimal total;
    // solo getters y setters...
    public void setEstado(String estado) {
        this.estado = estado; // sin validación
    }

    // Añadido
    protected Pedido() {
    }

    public Pedido(Long id, String estado, BigDecimal total) {
        this.id = id;
        this.estado = estado;
        this.total = total;
    }

    public String getEstado() {
        return estado;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
