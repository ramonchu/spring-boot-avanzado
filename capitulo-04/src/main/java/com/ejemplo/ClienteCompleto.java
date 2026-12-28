// Apartado 4.7.1: Proyecciones basadas en interfaz
package com.ejemplo;

import org.springframework.beans.factory.annotation.Value;

public interface ClienteCompleto {
    String getNombre();
    String getApellidos();
    @Value("#{target.nombre"
        + " + ' ' + target.apellidos}")
    String getNombreCompleto();
}
