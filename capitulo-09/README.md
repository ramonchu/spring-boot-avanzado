# Capítulo 9. Diseño de APIs REST

| Apartado | Ficheros |
|---|---|
| 9.1.7 ETags y caché HTTP: control de versiones de recursos | [`EtagConfig.java`](src/main/java/com/ejemplo/catalogo/etag/EtagConfig.java), [`ProductoEtagController.java`](src/main/java/com/ejemplo/catalogo/etag/ProductoEtagController.java) |
| 9.2.1 @RestController y @RequestMapping | [`catalogo/ProductoController.java`](src/main/java/com/ejemplo/catalogo/ProductoController.java) |
| 9.2.2 ResponseEntity y control de respuestas | [`catalogo/ProductoController.java`](src/main/java/com/ejemplo/catalogo/ProductoController.java) |
| 9.3.1 Pageable y Page en Spring Data | [`ListadoController.java`](src/main/java/com/ejemplo/catalogo/paginacion/ListadoController.java), [`application.properties`](src/main/resources/application.properties) |
| 9.3.2 Ordenación dinámica | [`catalogo/ProductoController.java`](src/main/java/com/ejemplo/catalogo/ProductoController.java) |
| 9.4.1 Versionado por URI y por cabecera | [`ProductoV2Controller.java`](src/main/java/com/ejemplo/catalogo/versiones/ProductoV2Controller.java) |
| 9.4.2 Estrategia de deprecación | [`ProductoV1Controller.java`](src/main/java/com/ejemplo/catalogo/versiones/ProductoV1Controller.java) |
| 9.5.1 Spring HATEOAS y EntityModel | [`catalogo/hateoas/ProductoController.java`](src/main/java/com/ejemplo/catalogo/hateoas/ProductoController.java) |
| 9.5.2 RepresentationModelAssembler | [`ProductoAssembler.java`](src/main/java/com/ejemplo/catalogo/hateoas/ProductoAssembler.java) |
| 9.6.1 Springdoc y configuración | [`OpenApiConfig.java`](src/main/java/com/ejemplo/catalogo/documentacion/OpenApiConfig.java) |
| 9.6.2 Anotaciones de documentación | [`ProductoDocumentadoController.java`](src/main/java/com/ejemplo/catalogo/documentacion/ProductoDocumentadoController.java), [`catalogo/documentacion/ProductoCrearDto.java`](src/main/java/com/ejemplo/catalogo/documentacion/ProductoCrearDto.java) |
| 9.6.3 Generación de clientes a partir de OpenAPI | [`pom.xml`](pom.xml) |
| 9.7.1 @ControllerAdvice y @ExceptionHandler | [`GlobalExceptionHandler.java`](src/main/java/com/ejemplo/catalogo/GlobalExceptionHandler.java) |
| 9.7.2 Estructura de respuesta de error | [`application.properties`](src/main/resources/application.properties) |
| 9.8.1 Bean Validation con @Valid | [`catalogo/ProductoCrearDto.java`](src/main/java/com/ejemplo/catalogo/ProductoCrearDto.java), [`GlobalExceptionHandler.java`](src/main/java/com/ejemplo/catalogo/GlobalExceptionHandler.java) |
| 9.8.2 Validaciones personalizadas | [`sku/SkuValido.java`](src/main/java/com/ejemplo/sku/SkuValido.java), [`sku/SkuValidator.java`](src/main/java/com/ejemplo/sku/SkuValidator.java), [`skuspring/SkuValido.java`](src/main/java/com/ejemplo/skuspring/SkuValido.java), [`skuspring/SkuValidator.java`](src/main/java/com/ejemplo/skuspring/SkuValidator.java) |
| 9.9.1 Autenticación con API Keys y Bearer Tokens | [`SecurityConfig.java`](src/main/java/com/ejemplo/seguridad/SecurityConfig.java) |
| 9.10.2 Implementación con Bucket4j | [`RateLimitingFilter.java`](src/main/java/com/ejemplo/catalogo/RateLimitingFilter.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-09 test
```

```bash
./mvnw -pl capitulo-09 spring-boot:run
curl 'localhost:8080/api/productos?page=0&size=5'
curl localhost:8080/api/hateoas/productos/1
```

La interfaz de Swagger está en `http://localhost:8080/swagger-ui.html`. Cuando un apartado cambia el mismo controlador de otra manera, su versión está en un paquete aparte y en otra ruta: `/api/listado`, `/api/etag`, `/api/hateoas`, `/api/documentado`, `/api/v1`.

Los clientes del apartado 9.6.3 se generan con la aplicación arrancada. Antes de generar el de Java, cambia en `pom.xml` la dirección de `inputSpec`, que es la de ejemplo del libro, por `http://localhost:8080/v3/api-docs`; queda en `capitulo-09/target/generated-sources/openapi`:

```bash
./mvnw -pl capitulo-09 -Pcliente-java generate-sources
npx @openapitools/openapi-generator-cli generate \
  -i http://localhost:8080/v3/api-docs \
  -g typescript-fetch \
  -o frontend/src/generated/api
```

## Lo que no está en un fichero

- 9.1.5 Recursos y URIs: esquema de rutas.
- 9.1.6 PUT vs. PATCH: cuándo usar cada uno: cuerpo de ejemplo: el libro no implementa PATCH.
- 9.3.1 Pageable y Page en Spring Data: respuesta de ejemplo.
- 9.6.3 Generación de clientes a partir de OpenAPI: orden de terminal, arriba.
- 9.7.2 Estructura de respuesta de error: respuesta de ejemplo.
- 9.10.2 Implementación con Bucket4j: cabeceras de ejemplo.
