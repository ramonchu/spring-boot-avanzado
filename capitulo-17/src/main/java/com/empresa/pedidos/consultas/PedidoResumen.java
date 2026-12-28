// Apartado 17.3.2: Modelo de consultas y proyecciones
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.empresa.pedidos.consultas;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// --- Del libro, 17.3.2
// Proyección de lectura: tabla
// desnormalizada actualizada por eventos
@Entity
@Table(name = "pedidos_resumen")
public class PedidoResumen {
    @Id private Long id;
    private String clienteNombre;
    private String estado;
    private BigDecimal total;
    private int numLineas;
    private LocalDateTime fechaConfirmacion;
    // getters y setters para cada campo
}
// --- Fin
