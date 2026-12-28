// Apartado 17.4.4: Event Store con Spring Data
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.empresa.pedidos.eventsourcing;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Getter
@Setter
// --- Del libro, 17.4.4
@Entity
@Table(name = "evento_store",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {
            "agregado_id", "version"}))
public class EventoStoreEntry {

    @Id
    @GeneratedValue(
        strategy = GenerationType.IDENTITY)
    private Long secuencia;

    private String agregadoId;
    private String agregadoTipo;
    private String eventoTipo;
    private Long version;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private String payload;

    private LocalDateTime ocurridoEn;
    // getters y setters para cada campo
}
// --- Fin
