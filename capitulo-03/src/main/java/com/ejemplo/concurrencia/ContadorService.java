// Apartado 3.7: Beans y concurrencia: qué es thread-safe en un singleton
package com.ejemplo.concurrencia;

import org.springframework.stereotype.Service;

// PELIGROSO: estado mutable en singleton
@Service
public class ContadorService {

    // No es thread-safe
    private int contador = 0;

    public int incrementar() {
        return ++contador; // Race condition
    }
}
