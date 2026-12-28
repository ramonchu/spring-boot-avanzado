# Capítulo 5. Spring Web MVC

| Apartado | Ficheros |
|---|---|
| 5.2.1 @RestController vs @Controller | [`ProductoApi.java`](src/main/java/com/ejemplo/producto/ProductoApi.java), [`ProductoWeb.java`](src/main/java/com/ejemplo/producto/ProductoWeb.java) |
| 5.2.2 @RequestMapping y variantes | [`PedidoController.java`](src/main/java/com/ejemplo/pedido/PedidoController.java) |
| 5.3.1 Jackson y la personalización de ObjectMapper | [`JacksonConfig.java`](src/main/java/com/ejemplo/config/JacksonConfig.java) |
| 5.3.2 Mensajes de error y respuestas de problema (RFC 9457) | [`FacturaController.java`](src/main/java/com/ejemplo/factura/FacturaController.java) |
| 5.3.3 Streaming de respuestas con ResponseBodyEmitter y SseEmitter | [`StreamingController.java`](src/main/java/com/ejemplo/streaming/StreamingController.java) |
| 5.4 CORS a nivel de controlador | [`ProductoController.java`](src/main/java/com/ejemplo/producto/ProductoController.java), [`WebMvcConfig.java`](src/main/java/com/ejemplo/config/WebMvcConfig.java) |
| 5.5.1 Bean Validation con @Valid | [`CrearClienteRequest.java`](src/main/java/com/ejemplo/cliente/CrearClienteRequest.java), [`ClienteController.java`](src/main/java/com/ejemplo/cliente/ClienteController.java), [`ValidacionExceptionHandler.java`](src/main/java/com/ejemplo/error/ValidacionExceptionHandler.java) |
| 5.5.2 Validadores personalizados | [`NifValido.java`](src/main/java/com/ejemplo/validacion/NifValido.java), [`NifValidator.java`](src/main/java/com/ejemplo/validacion/NifValidator.java) |
| 5.6.1 @ExceptionHandler y @ControllerAdvice | [`GlobalExceptionHandler.java`](src/main/java/com/ejemplo/error/GlobalExceptionHandler.java) |
| 5.7.2 HandlerInterceptor | [`TimingInterceptor.java`](src/main/java/com/ejemplo/config/TimingInterceptor.java), [`WebMvcConfig.java`](src/main/java/com/ejemplo/config/WebMvcConfig.java) |
| 5.7.3 HandlerMethodArgumentResolver personalizado | [`CurrentUser.java`](src/main/java/com/ejemplo/config/CurrentUser.java), [`CurrentUserResolver.java`](src/main/java/com/ejemplo/config/CurrentUserResolver.java), [`WebMvcConfig.java`](src/main/java/com/ejemplo/config/WebMvcConfig.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-05 test
```

```bash
./mvnw -pl capitulo-05 spring-boot:run
curl localhost:8080/api/productos/1
curl -i localhost:8080/api/facturas/99
curl -N localhost:8080/api/reportes/1/stream
```

La segunda devuelve un 404 con formato `ProblemDetail`. En el navegador, `http://localhost:8080/productos/1` muestra la vista de Thymeleaf.
