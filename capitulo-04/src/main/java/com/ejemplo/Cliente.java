// Apartado 4.10.1: @CreatedDate, @LastModifiedBy
package com.ejemplo;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "clientes")
@EntityListeners(
    AuditingEntityListener.class)
public class Cliente {
    @Id @GeneratedValue
    private Long id;
    @CreatedDate
    private Instant creadoEn;
    @LastModifiedDate
    private Instant modificadoEn;
    @CreatedBy
    private String creadoPor;
    @LastModifiedBy
    private String modificadoPor;

    // Añadido: los campos que usan las consultas del capítulo
    private String nombre;
    private String apellidos;
    private String email;
    private String dni;
    private boolean activo = true;
    private LocalDate fechaAlta;
    private LocalDate ultimoAcceso;

    protected Cliente() {
    }

    public Cliente(Long id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    public Cliente(String nombre, String apellidos, String dni, LocalDate fechaAlta) {
        this(null, nombre, nombre.toLowerCase() + "@ejemplo.com");
        this.apellidos = apellidos;
        this.dni = dni;
        this.fechaAlta = fechaAlta;
        this.ultimoAcceso = fechaAlta;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getEmail() {
        return email;
    }

    public Instant getCreadoEn() {
        return creadoEn;
    }

    public String getCreadoPor() {
        return creadoPor;
    }
}
