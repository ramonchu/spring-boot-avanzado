// Añadido: el texto lo da por hecho
package com.empresa.productos;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Producto {

    private final Long id;
    private final String nombre;
    private final double precio;
    private int stock = 1;

    public Producto(Long id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @JsonIgnore
    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
