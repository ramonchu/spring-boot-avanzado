// Añadido: el texto lo da por hecho
package com.ejemplo.streaming;

import java.io.IOException;
import org.springframework.stereotype.Service;

@Service
public class ReporteService {

    public interface Salida {
        void escribir(String linea) throws IOException;
    }

    public void generarPorLineas(Long id, Salida salida) throws IOException {
        for (int i = 1; i <= 3; i++) {
            salida.escribir("reporte " + id + ", línea " + i);
        }
    }
}
