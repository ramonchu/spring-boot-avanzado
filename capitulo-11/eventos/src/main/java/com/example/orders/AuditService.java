// Añadido: el texto lo da por hecho
package com.example.orders;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AuditService {

    public void log(Long orderId) {
        log.info("Auditada la orden {}", orderId);
    }
}
