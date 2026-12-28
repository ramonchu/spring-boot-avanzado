// Añadido: el texto lo da por hecho
package com.empresa.logistica.dominio;

public record NumeroAlbaran(String valor) {

    public static NumeroAlbaran de(String valor) {
        return new NumeroAlbaran(valor);
    }
}
