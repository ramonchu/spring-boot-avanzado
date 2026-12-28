// Apartado 3.9.2: Inyección con genéricos y ObjectProvider
package com.ejemplo.notificacion;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {

    private final
        ObjectProvider<Notificador> prov;

    public NotificacionService(
            ObjectProvider<Notificador> p) {
        this.prov = p;
    }

    public void notificarTodos(String m) {
        prov.orderedStream()
            .forEach(n -> n.enviar(m));
    }

    public void siDisponible(String m) {
        prov.ifAvailable(
            n -> n.enviar(m));
    }
}
