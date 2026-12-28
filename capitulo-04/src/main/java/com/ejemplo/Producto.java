// Apartado 4.6: Optimistic locking con @Version
package com.ejemplo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import java.math.BigDecimal;

@Entity
public class Producto {

    @Id @GeneratedValue
    private Long id;

    private String nombre;
    private BigDecimal precio;

    @Version
    private Long version;

    // Añadido
    private String categoria;

    protected Producto() {
    }

    public Producto(String nombre, String categoria, BigDecimal precio) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
}
