// Apartado 4.8.2: El contexto de persistencia y por qué @Transactional debe estar en el
//   servicio
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class TransferenciaService {

    private final CuentaRepository cuentaRepo;

    public TransferenciaService(CuentaRepository cuentaRepo) {
        this.cuentaRepo = cuentaRepo;
    }

    // --- Del libro, 4.8.2
    // PROBLEMA: múltiples transacciones
    public void transferir(
            Long origen, Long destino,
            BigDecimal importe) {
        // Transacción 1: descuenta del origen
        cuentaRepo.descontar(origen, importe);
        // Si aquí falla...
        // Transacción 2: añade al destino
        cuentaRepo.acreditar(destino, importe);
        // Transacción 1 ya está committed
        // El dinero desapareció
    }
    // --- Fin
}
