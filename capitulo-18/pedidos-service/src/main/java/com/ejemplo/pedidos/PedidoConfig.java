// Apartado 18.4.3: Refresh y bus de configuración
package com.ejemplo.pedidos;

import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Service;

@Service
@RefreshScope
public class PedidoConfig {

    @Value("${pedidos.max-lineas}")
    private int maxLineas;

    @Value("${pedidos.timeout-confirmacion}")
    private Duration timeoutConfirmacion;

    public int getMaxLineas() {
        return maxLineas;
    }
}
