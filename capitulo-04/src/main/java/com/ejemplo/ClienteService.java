// Apartado 4.4.2: Specifications y Querydsl
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo;

import static com.ejemplo.ClienteSpecs.activo;
import static com.ejemplo.ClienteSpecs.emailComo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    private final ClienteBusquedaRepository clienteRepo;

    public ClienteService(ClienteBusquedaRepository clienteRepo) {
        this.clienteRepo = clienteRepo;
    }

    public Page<Cliente> buscar(String email, Pageable pageable) {
        // --- Del libro, 4.4.2
        Specification<Cliente> spec = activo();
        if (email != null) {
            spec = spec.and(emailComo(email));
        }
        Page<Cliente> res =
            clienteRepo.findAll(spec, pageable);
        // --- Fin
        return res;
    }
}
