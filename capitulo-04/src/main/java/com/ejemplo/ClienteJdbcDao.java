// Apartado 4.1: El problema del boilerplate JDBC/SQL
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ClienteJdbcDao {

    private final JdbcTemplate jdbcTemplate;

    public ClienteJdbcDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // --- Del libro, 4.1
    // Con JdbcTemplate: mucho mejor, pero aún manual
    public List<Cliente> findByActivo(
            boolean activo) {
        return jdbcTemplate.query(
            "SELECT * FROM clientes " +
            "WHERE activo = ?",
            (rs, row) -> new Cliente(
                rs.getLong("id"),
                rs.getString("nombre"),
                rs.getString("email")
            ),
            activo
        );
    }
    // --- Fin
}
