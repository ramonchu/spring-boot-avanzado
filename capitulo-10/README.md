# Capítulo 10. Integración Spring Boot + React

| Apartado | Ficheros |
|---|---|
| 10.2.2 Proxy de desarrollo con Vite | [`vite.config.ts`](frontend/vite.config.ts) |
| 10.3.2 Configuración de TypeScript y Vite | [`tsconfig.json`](frontend/tsconfig.json) |
| 10.4.1 Cliente HTTP con fetch y tipos | [`api.ts`](frontend/src/services/api.ts) |
| 10.4.2 Interceptores y manejo de errores | [`useApiError.ts`](frontend/src/hooks/useApiError.ts) |
| 10.5.1 React Query para estado del servidor | [`useProductos.ts`](frontend/src/hooks/useProductos.ts) |
| 10.5.2 Context API para estado global | [`useAuth.tsx`](frontend/src/hooks/useAuth.tsx) |
| 10.6.1 React Hook Form | [`ProductoForm.tsx`](frontend/src/components/ProductoForm.tsx) |
| 10.6.2 Validación con Zod | [`producto.ts`](frontend/src/types/producto.ts) |
| 10.7.1 Build del frontend con Maven | [`pom.xml`](pom.xml) |
| 10.7.2 Estrategias de caché para assets estáticos | [`WebMvcConfig.java`](src/main/java/com/ejemplo/web/WebMvcConfig.java) |
| 10.7.3 Servir contenido estático desde Spring Boot | [`SpaController.java`](src/main/java/com/ejemplo/web/SpaController.java) |
| 10.8.1 Configuración de CORS en Spring | [`CorsConfig.java`](src/main/java/com/ejemplo/seguridad/CorsConfig.java) |
| 10.8.2 Configuración de CORS en producción | [`CorsConfig.java`](src/main/java/com/ejemplo/seguridad/CorsConfig.java) |
| 10.8.3 Content Security Policy para SPAs | [`CspConfig.java`](src/main/java/com/ejemplo/seguridad/CspConfig.java) |
| 10.8.4 Tokens CSRF con React | [`SecurityConfig.java`](src/main/java/com/ejemplo/seguridad/SecurityConfig.java), [`csrf.ts`](frontend/src/services/csrf.ts) |
| 10.9.1 Server-Sent Events con Spring Boot | [`EventoController.java`](src/main/java/com/ejemplo/eventos/EventoController.java), [`SseService.java`](src/main/java/com/ejemplo/eventos/SseService.java), [`useEventosEnTiempoReal.ts`](frontend/src/hooks/useEventosEnTiempoReal.ts) |
| 10.9.2 WebSockets para comunicación bidireccional | [`WebSocketConfig.java`](src/main/java/com/ejemplo/eventos/WebSocketConfig.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-10 test
```

El `package` de Maven descarga Node, compila el frontend y lo mete en el `jar` (apartado 10.7.1):

```bash
./mvnw -pl capitulo-10 package
java -jar capitulo-10/target/capitulo-10-1.0.0.jar
```

Se entra en `http://localhost:8080` con el usuario `ana` y la contraseña `clave`. Para desarrollar, arranca el backend con el perfil `dev`, que activa el CORS del apartado 10.8.1, y en otra terminal el servidor de Vite del apartado 10.2.2, que sirve el frontend en `http://localhost:3000`:

```bash
java -jar capitulo-10/target/capitulo-10-1.0.0.jar --spring.profiles.active=dev
```

```bash
cd capitulo-10/frontend
npm ci
npm run dev
```

`npm run typecheck` comprueba los tipos.

## Dos cosas que parecen fallos y no lo son

- El botón «Crear» del formulario valida y escribe en la consola, como en el libro. El alta de verdad la hace «Añadir una silla».
- Al recargar la página se vuelve a la entrada: `useAuth` guarda la sesión en memoria.

## Lo que no está en un fichero

- 10.1 Arquitectura Backend-for-Frontend (BFF): esquema.
- 10.3.1 Estructura del proyecto frontend: esquema de carpetas; el frontend lo sigue.
- 10.3.1 Estructura del proyecto frontend: la alternativa por *features*; el frontend no la sigue.
- 10.7.2 Estrategias de caché para assets estáticos: nombres de fichero de ejemplo.
