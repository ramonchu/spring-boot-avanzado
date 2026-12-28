# Capítulo 1. Anatomía de una aplicación Spring Boot

| Apartado | Ficheros |
|---|---|
| 1.2.1 La anotación @SpringBootApplication | [`arranque/Application.java`](aplicacion/src/main/java/com/ejemplo/arranque/Application.java) |
| 1.2.2 Personalización del arranque | [`personalizacion/Application.java`](aplicacion/src/main/java/com/ejemplo/personalizacion/Application.java) |
| 1.3.6 ApplicationReadyEvent | [`ArranqueListener.java`](aplicacion/src/main/java/com/ejemplo/arranque/ArranqueListener.java) |
| 1.4.1 El fichero spring.factories y META-INF/spring | [`MiDataSourceAutoConfiguration.java`](aplicacion/src/main/java/com/ejemplo/MiDataSourceAutoConfiguration.java), [`org.springframework.boot.autoconfigure.AutoConfiguration.imports`](aplicacion/src/main/resources/META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports) |
| 1.4.2 Condiciones: @ConditionalOnClass, @ConditionalOnProperty | [`CacheConfiguration.java`](aplicacion/src/main/java/com/ejemplo/CacheConfiguration.java) |
| 1.6.2 Crear un starter propio | [`MiServicioAutoConfiguration.java`](mi-servicio-spring-boot-autoconfigure/src/main/java/com/ejemplo/miservicio/MiServicioAutoConfiguration.java), [`application.yml`](aplicacion/src/main/resources/application.yml) |
| 1.7.1 Configuración por defecto | [`application.yml`](aplicacion/src/main/resources/application.yml) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-01/aplicacion -am test
```

La aplicación trae dos clases principales: `com.ejemplo.arranque.Application` (la del `jar`) y `com.ejemplo.personalizacion.Application` (apartado 1.2.2).

```bash
./mvnw -pl capitulo-01/aplicacion -am package -DskipTests
java -jar capitulo-01/aplicacion/target/mi-aplicacion.jar \
  --spring.profiles.active=dev --debug
```

`--debug` imprime el informe de condiciones del apartado 1.5.1. El perfil `dev` usa H2 en memoria; sin él, la aplicación espera el PostgreSQL de `application.yml`. Como el libro fija `context-path: /api`, el endpoint del apartado 1.5.2 queda en:

```bash
curl http://localhost:8080/api/actuator/conditions | python3 -m json.tool
```

## Lo que no está en un fichero

- 1.5.1 El flag --debug en el arranque: orden de terminal, arriba.
- 1.5.1 El flag --debug en el arranque: salida de ejemplo.
- 1.5.2 El endpoint /actuator/conditions: orden de terminal, arriba.
- 1.7.2 Perfiles de ejecución: orden de terminal, arriba.
