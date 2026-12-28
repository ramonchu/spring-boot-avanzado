// Añadido: el texto lo da por hecho
package com.empresa.logistica.dominio;

public record Transportista(String nombre) {

    public static Transportista de(String nombre) {
        return new Transportista(nombre);
    }
}
