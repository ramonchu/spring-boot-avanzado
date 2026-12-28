# Spring Boot Avanzado: código de los ejemplos

Código de acompañamiento del libro [*Spring Boot Avanzado. Guía completa para
desarrolladores Java con experiencia*](https://ramonarnau.com/libros/spring-boot-avanzado),
de Ramón Arnau Gómez, edición de diciembre de 2026.

Hay una carpeta por capítulo, con el código del texto montado en aplicaciones
que compilan y se prueban. El README de cada carpeta dice en qué fichero está
cada apartado y cómo se arranca.

## Capítulos

| Carpeta | Capítulo | Qué hay | Docker para las pruebas |
|---|---|---|---|
| [1](capitulo-01) | Anatomía de una aplicación Spring Boot | Eventos de arranque, condiciones, autoconfiguración y un *starter* propio |  |
| [2](capitulo-02) | Configuración avanzada | Perfiles, `@ConfigurationProperties`, `EnvironmentPostProcessor` y condiciones propias |  |
| [3](capitulo-03) | Inyección de dependencias en profundidad | Inyección, ámbitos, ciclo de vida, cualificadores y los antipatrones |  |
| [4](capitulo-04) | Spring Data y persistencia | Repositorios, consultas, N+1, bloqueo optimista, transacciones y auditoría, con H2 |  |
| [5](capitulo-05) | Spring Web MVC | Controladores REST y vistas, validación, errores, *streaming* e interceptores |  |
| [6](capitulo-06) | Spring Security | Seis aplicaciones: formulario, base de datos, sesiones, JWT, OAuth2 y cabeceras |  |
| [7](capitulo-07) | Testing con Spring Boot | *Slices*, Mockito, WireMock, Testcontainers, JaCoCo y un contrato entre dos módulos | Sí |
| [8](capitulo-08) | Observabilidad | Actuator, métricas, trazas, logs en JSON, y reglas de Prometheus |  |
| [9](capitulo-09) | Diseño de APIs REST | API de productos: paginación, versiones, HATEOAS, OpenAPI, ETag y límite de peticiones |  |
| [10](capitulo-10) | Integración Spring Boot + React | Backend y frontend de React en un solo `jar`, con CSRF, CSP, SSE y WebSocket |  |
| [11](capitulo-11) | Mensajería y eventos | Eventos de Spring, RabbitMQ, Kafka, Avro y Outbox, un módulo cada uno | Sí |
| [12](capitulo-12) | Tareas programadas y batch | `@Scheduled` y `@Async`, Quartz y Spring Batch | Sí |
| [13](capitulo-13) | Caché y rendimiento | Caffeine, Redis, invalidación, consultas JPA y un cliente WebFlux | Sí |
| [14](capitulo-14) | Despliegue y operaciones | Proyecto autónomo con Dockerfile, manifiestos de Kubernetes y *pipeline* |  |
| [15](capitulo-15) | Arquitectura hexagonal y puertos y adaptadores | Pedidos con puertos y adaptadores, y ArchUnit que vigila las dependencias |  |
| [16](capitulo-16) | Domain-Driven Design con Spring | Agregados, objetos de valor, repositorios y eventos entre contextos |  |
| [17](capitulo-17) | CQRS y Event Sourcing | Comandos y consultas separados, almacén de eventos, saga y *snapshots*, con PostgreSQL | Sí |
| [18](capitulo-18) | Microservicios con Spring Cloud | Eureka, Config Server, Gateway y dos servicios con Resilience4j | Sí |
| [19](capitulo-19) | Comunicación entre servicios | REST, gRPC, Kafka con Spring Cloud Stream, saga y contratos entre cuatro servicios | Sí |
| [20](capitulo-20) | Plataforma y operaciones distribuidas | Servicio con logs, métricas y trazas; manifiestos, ArgoCD, Istio, Vault y *pipeline* |  |

## Cómo se usa con el libro

Busca el apartado en la tabla del README del capítulo y abre el fichero. Los
bloques del libro se reconocen así:

- Un fichero que empieza por `// Apartado 5.6.1: …` (o `#`, según el lenguaje)
  es el código de ese apartado, tal como está impreso, con las importaciones
  que el texto omite.
- Si el libro da solo un fragmento, el resto de la clase es lo mínimo para que
  funcione. El fragmento va entre `// --- Del libro, 5.6.1` y `// --- Fin`.
- `// Añadido` marca lo que no está en el texto: clases que se dan por hechas,
  datos de ejemplo y las pruebas. Los `pom.xml` son añadidos, salvo los
  bloques que citan su apartado, y también `package.json`, `index.html`, el
  `.dockerignore` del capítulo 14 y los
  ficheros de datos, que no admiten la marca o no la llevan.

El README de cada capítulo termina con lo que el libro muestra y aquí no es un
fichero: órdenes de terminal, esquemas y salidas de ejemplo.

## Requisitos

- Java 21. Maven lo descarga el `mvnw`.
- Docker, para las pruebas que lo indican en la tabla: usan Testcontainers con
  PostgreSQL, Redis, RabbitMQ y Kafka.
- Conexión a internet la primera vez.
- El puerto 8080 libre durante las pruebas: lo usan los *stubs* de los
  contratos de los capítulos 7 y 19, como en el libro.

Node solo hace falta para el servidor de desarrollo del capítulo 10 y para el
cliente de TypeScript del 9; el build de Maven descarga el suyo.

## Órdenes

Todo, desde la raíz:

```bash
git clone https://github.com/ramonchu/spring-boot-avanzado.git
cd spring-boot-avanzado
./mvnw verify
```

Sin Docker, se compila todo y se ejecutan las pruebas que no lo usan:

```bash
./mvnw verify -DskipITs
```

Un solo capítulo, por ejemplo el 5:

```bash
./mvnw -pl capitulo-05 test
```

Los capítulos con varias aplicaciones tienen un módulo por aplicación; la orden
exacta está en su README. En Windows, `mvnw.cmd` en lugar de `./mvnw`; no se ha
probado.

Si Docker es colima, Testcontainers necesita dos variables:

```bash
export DOCKER_HOST="unix://${HOME}/.colima/default/docker.sock"
export TESTCONTAINERS_DOCKER_SOCKET_OVERRIDE=/var/run/docker.sock
```

Las contraseñas del código (`clave`, `s3cret`…) son de ejemplo. No las lleves a
un sistema real.

## Versiones

| Pieza | Versión |
|---|---|
| Java | 21 (Temurin) |
| Spring Boot | 3.5.16 |
| Spring Cloud | 2025.0.3 |
| Maven | 3.9.16 |
| Testcontainers, Resilience4j, Hibernate… | las que fijan Spring Boot y Spring Cloud |
| springdoc-openapi | 2.8.17 |
| Bucket4j | 7.6.1 |
| grpc-spring-boot-starter y gRPC | 2.15.0 y 1.58.0 |
| Avro y Confluent | 1.11.5 y 7.9.11 |
| Node, React y Vite | 24.24.0, 19.3.1 y 8.4.6 |
| Imágenes de las pruebas | `postgres:16-alpine`, `redis:7-alpine`, `rabbitmq:4-alpine`, `confluentinc/cp-kafka:7.5.0` |

`.mvn/maven.config` cambia el transporte con el que Maven descarga las
bibliotecas: con el de serie, el plugin de Spring Cloud Contract hace fallar la
primera compilación (`BasicAuthCache cannot be cast to AuthCache`).

Las del frontend están fijadas en `capitulo-10/frontend/package-lock.json`.

## Diferencias con la edición impresa

Ningún ejemplo ha necesitado corrección. Estas son las diferencias de montaje:

- Cuando el libro da varias versiones de una clase con el mismo nombre, cada una
  está en su paquete; por ejemplo, las dos `PedidoService` del capítulo 20.
- Capítulo 5: `WebMvcConfig` aparece en el texto en tres fragmentos, dos con su
  constructor. Aquí es una sola clase, con un constructor que recibe las dos
  dependencias.
- Capítulo 19: la clase `PedidosTest` del apartado 19.7.1, que el libro da
  abreviada, la genera el plugin al compilar.
- Los fragmentos de YAML de un mismo capítulo van juntos en `application.yml`;
  si dos se contradicen, en ficheros o perfiles distintos.
- Los *pipelines* de los capítulos 14 y 20 están en la carpeta de su capítulo y
  GitHub no los ejecuta. El de este repositorio es
  [`.github/workflows/pruebas.yml`](.github/workflows/pruebas.yml).

## Qué no comprueban las pruebas

Los manifiestos de Kubernetes, Istio, ArgoCD, Sealed Secrets y External Secrets
no se han aplicado en un clúster. Las imágenes nativas y las de Buildpacks de los
capítulos 14 y 20 no se han construido; las de sus Dockerfile, sí.

## Licencia

El código se publica con la licencia MIT (ver [`LICENSE`](LICENSE)): puedes
usarlo, copiarlo y cambiarlo libremente. Los `mvnw` y `mvnw.cmd` son el envoltorio
de Apache Maven y conservan la suya, Apache 2.0, con el texto en
[`LICENSE-APACHE-2.0.txt`](LICENSE-APACHE-2.0.txt). El texto del libro no forma
parte de este repositorio.
