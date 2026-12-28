// Añadido: repositorio con JpaSpecificationExecutor, como pide el apartado 4.4.3.
package com.ejemplo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ClienteBusquedaRepository
    extends JpaRepository<Cliente, Long>, JpaSpecificationExecutor<Cliente> {
}
