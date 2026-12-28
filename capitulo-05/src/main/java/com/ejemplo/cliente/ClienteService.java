// Añadido: el texto lo da por hecho
package com.ejemplo.cliente;

import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    public Cliente crear(CrearClienteRequest dto) {
        return new Cliente(1L, dto.nombre(), dto.correo());
    }
}
