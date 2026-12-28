// Añadido: el texto lo da por hecho
package com.ejemplo.registro;

import java.util.ArrayList;
import java.util.List;

public class Auditor {

    private final String origen;
    private final List<String> entradas = new ArrayList<>();

    public Auditor(String origen) {
        this.origen = origen;
    }

    public void registrar(String entrada) {
        entradas.add(origen + ": " + entrada);
    }

    public List<String> entradas() {
        return entradas;
    }
}
