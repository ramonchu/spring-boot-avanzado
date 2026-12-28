// Apartado 6.3.2: Autenticación con base de datos
package com.ejemplo.basededatos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Collection;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity @Table(name = "usuarios")
public class Usuario implements UserDetails {
    @Id @GeneratedValue(
        strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String rol;

    @Override
    public Collection<? extends
            GrantedAuthority> getAuthorities() {
        return List.of(
            new SimpleGrantedAuthority(rol));
    }
    public Long getId() { return id; }
    @Override
    public String getUsername() {
        return username;
    }
    @Override
    public String getPassword() {
        return password;
    }
    // isAccountNonExpired, isEnabled, etc.
    // retornan true

    // Añadido (los métodos isXxx ya devuelven true por defecto en UserDetails)
    protected Usuario() {
    }

    public Usuario(String username, String password, String rol) {
        this.username = username;
        this.password = password;
        this.rol = rol;
    }
}
