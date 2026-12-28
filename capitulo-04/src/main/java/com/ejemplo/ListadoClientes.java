// Apartado 4.9: Paginación: Page frente a Slice
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ListadoClientes {

    private final ClienteRepository clienteRepo;

    public ListadoClientes(ClienteRepository clienteRepo) {
        this.clienteRepo = clienteRepo;
    }

    public String primeraPagina() {
        // --- Del libro, 4.9
        // Uso en el servicio
        Page<Cliente> pagina = clienteRepo
            .findByActivoTrue(
                PageRequest.of(0, 20,
                    Sort.by("nombre")));
        int totalPaginas = pagina.getTotalPages();
        long totalElementos =
            pagina.getTotalElements();
        List<Cliente> contenido =
            pagina.getContent();
        // --- Fin
        return contenido.size() + " de " + totalElementos + ", " + totalPaginas + " páginas";
    }
}
