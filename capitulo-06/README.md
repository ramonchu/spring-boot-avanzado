# Capítulo 6. Spring Security

| Apartado | Ficheros |
|---|---|
| 6.1.1 SecurityFilterChain y el filtro de delegación | [`SecurityConfig.java`](src/main/java/com/ejemplo/formulario/SecurityConfig.java) |
| 6.1.2 SecurityContext y Authentication | [`PerfilController.java`](src/main/java/com/ejemplo/formulario/PerfilController.java) |
| 6.3.1 UserDetailsService e InMemoryUserDetailsManager | [`SecurityConfig.java`](src/main/java/com/ejemplo/formulario/SecurityConfig.java) |
| 6.3.2 Autenticación con base de datos | [`Usuario.java`](src/main/java/com/ejemplo/basededatos/Usuario.java), [`UsuarioService.java`](src/main/java/com/ejemplo/basededatos/UsuarioService.java) |
| 6.3.3 Gestión de sesiones: stateful vs stateless | [`SesionesConfig.java`](src/main/java/com/ejemplo/sesiones/SesionesConfig.java) |
| 6.4.1 Autorización basada en roles y permisos | [`RolesConfig.java`](src/main/java/com/ejemplo/basededatos/RolesConfig.java) |
| 6.4.2 Seguridad a nivel de método con @PreAuthorize | [`MethodSecurityConfig.java`](src/main/java/com/ejemplo/basededatos/MethodSecurityConfig.java), [`PedidoService.java`](src/main/java/com/ejemplo/basededatos/PedidoService.java) |
| 6.5.1 Resource Server con JWT | [`JwtConfig.java`](src/main/java/com/ejemplo/jwt/JwtConfig.java), [`application-jwt.yml`](src/main/resources/application-jwt.yml) |
| 6.5.3 Login con OAuth2 (Google, GitHub) | [`application-oauth2login.yml`](src/main/resources/application-oauth2login.yml) |
| 6.6.2 CSRF, CORS y cabeceras de seguridad | [`CabecerasConfig.java`](src/main/java/com/ejemplo/cabeceras/CabecerasConfig.java) |
| 6.6.3 Auditoría de seguridad: registrar intentos de acceso fallidos | [`SecurityAuditListener.java`](src/main/java/com/ejemplo/auditoria/SecurityAuditListener.java) |
| 6.6.4 Protección contra ataques comunes | [`SesionesConfig.java`](src/main/java/com/ejemplo/sesiones/SesionesConfig.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-06 test
```

Hay una aplicación por esquema de seguridad, cada una en su paquete y con su clase principal: `formulario`, `basededatos`, `sesiones`, `jwt`, `oauth2login` y `cabeceras`. Por defecto arranca `basededatos`, con los usuarios `ana` y `admin`, los dos con la contraseña `clave`:

```bash
./mvnw -pl capitulo-06 spring-boot:run
curl -i -u ana localhost:8080/api/datos
curl -i -u ana localhost:8080/admin/panel
```

`curl` pide la contraseña. La segunda petición responde 403. Para arrancar otra, añade `-Dspring-boot.run.main-class`, por ejemplo `-Dspring-boot.run.main-class=com.ejemplo.sesiones.SesionesApplication`. Las de `jwt` y `oauth2login` necesitan un proveedor de identidad de verdad; sus pruebas lo sustituyen.
