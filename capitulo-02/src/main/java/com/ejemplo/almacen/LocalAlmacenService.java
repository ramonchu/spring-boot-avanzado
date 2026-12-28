// Añadido: el texto lo da por hecho
package com.ejemplo.almacen;

public class LocalAlmacenService implements AlmacenService {

    @Override
    public String destino() {
        return "local";
    }
}
