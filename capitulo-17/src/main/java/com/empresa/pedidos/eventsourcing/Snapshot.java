// Añadido: el texto lo da por hecho
package com.empresa.pedidos.eventsourcing;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "snapshots")
@Getter
@Setter
public class Snapshot {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String agregadoId;
    private long version;
    @Column(columnDefinition = "text")
    private String estado;
}
