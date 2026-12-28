// Añadido: prueba del apartado 12.3.
package com.ejemplo.asincrono;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AsincronoTest {

    @Autowired
    PedidoService pedidos;
    @Autowired
    ReportService informes;

    @Test
    void se_ejecuta_en_el_pool_propio() {
        assertThat(new String(pedidos.pdf(7L).join())).startsWith("%PDF 7 async-");
    }

    @Test
    void el_fallo_lo_resuelve_quien_llama() {
        assertThat(pedidos.pdf(-1L).join()).isEmpty();
        assertThat(informes.generarPdf(-1L)).failsWithin(Duration.ofSeconds(5));
    }
}
