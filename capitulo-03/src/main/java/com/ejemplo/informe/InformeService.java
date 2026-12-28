// Apartado 3.4.2: Inyección por setter y por campo
package com.ejemplo.informe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InformeService {

    private ExportadorPdf exportador;

    @Autowired(required = false)
    public void setExportador(
            ExportadorPdf exportador) {
        this.exportador = exportador;
    }

    // Añadido
    public boolean puedeExportar() {
        return exportador != null;
    }
}
