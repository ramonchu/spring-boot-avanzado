// Apartado 6.4.2: Seguridad a nivel de método con @PreAuthorize
package com.ejemplo.basededatos;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@Configuration @EnableMethodSecurity
public class MethodSecurityConfig {}
