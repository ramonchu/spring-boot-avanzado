// Apartado 16.2.1: Construyendo el vocabulario compartido
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.empresa.logistica.dominio;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class AlbaranTest {

    // --- Del libro, 16.2.1
    @Test
    void expedirAlbaran_registraTransportista_yEstado() {
        // Lenguaje de negocio, legible por el experto
        Albaran albaran = new Albaran(
            NumeroAlbaran.de("ALB-2024-001"),
            destinatario("Empresa S.L."),
            lineas(lineaEnvio("REF-001", 5)));

        Transportista transportista =
            Transportista.de("SEUR");

        albaran.expedir(transportista);

        assertThat(albaran.estado())
            .isEqualTo(EstadoEnvio.EN_TRANSITO);
        assertThat(albaran.transportista())
            .isEqualTo(transportista);
    }
    // --- Fin

    static Destinatario destinatario(String nombre) {
        return new Destinatario(nombre);
    }

    static List<LineaEnvio> lineas(LineaEnvio... lineas) {
        return List.of(lineas);
    }

    static LineaEnvio lineaEnvio(String referencia, int cantidad) {
        return new LineaEnvio(referencia, cantidad);
    }
}
