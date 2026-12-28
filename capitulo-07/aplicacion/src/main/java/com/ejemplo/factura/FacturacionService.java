// Añadido: el texto lo da por hecho
package com.ejemplo.factura;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

@Service
public class FacturacionService {

    record Cliente(long id, boolean activo, String nombre) {
    }

    private final RestClient clientes;

    public FacturacionService(RestClient.Builder builder, @Value("${clientes.url}") String url) {
        this.clientes = builder.baseUrl(url).build();
    }

    public Factura crearFactura(Long clienteId, List<LineaFactura> lineas) {
        try {
            var cliente = clientes.get().uri("/clientes/{id}", clienteId)
                .retrieve().body(Cliente.class);
            return new Factura(cliente.nombre(),
                lineas.stream().mapToDouble(LineaFactura::importe).sum());
        } catch (HttpServerErrorException | ResourceAccessException e) {
            throw new ServicioNoDisponibleException(e);
        }
    }
}
