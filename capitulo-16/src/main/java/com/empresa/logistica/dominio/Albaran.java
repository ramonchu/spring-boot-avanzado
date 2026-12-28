// Apartado 16.3.3: Lenguaje ubicuo en la práctica
package com.empresa.logistica.dominio;

import java.util.ArrayList;
import java.util.List;

// El lenguaje del negocio se refleja
// directamente en las clases
public class Albaran {

    private final NumeroAlbaran numero;
    private final Destinatario destinatario;
    private final List<LineaEnvio> lineas;
    private EstadoEnvio estado;
    private Transportista transportista;

    public void expedir(
            Transportista transportista) {
        validarLineasCompletas();
        this.estado =
            EstadoEnvio.EN_TRANSITO;
        this.transportista = transportista;
        // El evento usa el vocabulario
        // exacto del experto de dominio
        registrarEvento(
            new AlbaranExpedido(
                this.numero,
                transportista));
    }

    // Añadido: el constructor y lo que usa expedir()
    private final List<Object> eventos = new ArrayList<>();

    public Albaran(NumeroAlbaran numero, Destinatario destinatario, List<LineaEnvio> lineas) {
        this.numero = numero;
        this.destinatario = destinatario;
        this.lineas = List.copyOf(lineas);
        this.estado = EstadoEnvio.PREPARADO;
    }

    private void validarLineasCompletas() {
        if (lineas.isEmpty() || lineas.stream().anyMatch(l -> l.cantidad() <= 0)) {
            throw new IllegalStateException("El albarán tiene líneas incompletas");
        }
    }

    private void registrarEvento(Object evento) {
        eventos.add(evento);
    }

    public EstadoEnvio estado() {
        return estado;
    }

    public Transportista transportista() {
        return transportista;
    }

    public Destinatario destinatario() {
        return destinatario;
    }

    public List<Object> eventos() {
        return List.copyOf(eventos);
    }
}
