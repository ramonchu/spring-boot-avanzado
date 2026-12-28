// Apartado 4.8.3: Propagación y aislamiento
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditoriaService {

    private final AuditoriaRepository auditoriaRepo;

    public AuditoriaService(AuditoriaRepository auditoriaRepo) {
        this.auditoriaRepo = auditoriaRepo;
    }

    // --- Del libro, 4.8.3
    @Transactional(
        propagation = Propagation.REQUIRES_NEW)
    public void registrarAuditoria(
            String accion, Long entidadId) {
        auditoriaRepo.save(
            new Auditoria(accion, entidadId));
    }
    // --- Fin
}
