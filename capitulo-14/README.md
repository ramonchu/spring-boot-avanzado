# Capítulo 14. Despliegue y operaciones

| Apartado | Ficheros |
|---|---|
| 14.2.2 GraalVM Native Image con Spring Boot 3 | [`pom.xml`](pom.xml) |
| 14.2.3 Dockerfile multietapa | [`Dockerfile`](Dockerfile), [`Dockerfile.memoria`](Dockerfile.memoria) |
| 14.2.5 Configuración de la JVM para contenedores | [`Dockerfile.memoria`](Dockerfile.memoria) |
| 14.3.1 Perfiles y variables de entorno | [`application-prod.yml`](src/main/resources/application-prod.yml) |
| 14.3.2 Secrets y configuración externa | [`application.yml`](src/main/resources/application.yml) |
| 14.4.1 Pipeline con GitHub Actions | [`ci.yml`](.github/workflows/ci.yml) |
| 14.5.1 Deployment y Service | [`deployment.yml`](k8s/deployment.yml), [`service.yml`](k8s/service.yml) |
| 14.5.2 Health probes en Kubernetes: liveness, readiness y startup | [`configuracion.yml`](k8s/configuracion.yml), [`deployment.yml`](k8s/deployment.yml), [`application.yml`](src/main/resources/application.yml) |
| 14.5.3 Zero-downtime deployments y graceful shutdown | [`application.yml`](src/main/resources/application.yml) |
| 14.5.4 ConfigMaps y Secrets: gestión de configuración en Kubernetes | [`external-secret.yml`](k8s/con-vault/external-secret.yml) |
| 14.6.1 Logging centralizado con ELK | [`logback-spring.xml`](src/main/resources/logback-spring.xml) |
| 14.6.2 Alertas y rollback | [`alertas.yml`](prometheus/alertas.yml) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-14 test
```

`myapp` es un proyecto autónomo, con su propio `mvnw`, porque el Dockerfile copia la carpeta entera. Las órdenes del capítulo se dan desde `capitulo-14`:

```bash
cd capitulo-14
./mvnw clean package -DskipTests
java -jar target/myapp-1.0.0.jar
java -Djarmode=layertools \
  -jar target/myapp-1.0.0.jar extract --destination target/capas
```

```bash
docker build -t myapp .
docker build -t myapp:memoria -f Dockerfile.memoria .
```

El segundo Dockerfile fija la memoria de la JVM (14.2.5). Las otras opciones de ese apartado son alternativas y se añaden al `ENTRYPOINT`: `-XX:+UseSerialGC` con memoria restringida, o `-XX:+UseZGC -XX:+ZGenerational` para minimizar pausas.

Estas piden GraalVM, la primera, y Docker con varios gigabytes, las otras dos:

```bash
./mvnw -Pnative native:compile
./mvnw spring-boot:build-image -Pnative
./mvnw spring-boot:build-image \
  -Dspring-boot.build-image.imageName=myapp:latest
```

La *readiness* del capítulo incluye la base de datos y Redis: sin ellos, `/actuator/health/readiness` responde 503 y Kubernetes no manda tráfico al pod. Los manifiestos de `k8s/` llevan los nombres de imagen del libro, que no existen en ningún registro; cámbialos antes de aplicarlos. Para volver a una revisión anterior:

```bash
kubectl rollout undo deployment/myapp
kubectl rollout undo deployment/myapp --to-revision=3
```

## Lo que no está en un fichero

- 14.1.1 Fat JAR y layered JAR: órdenes de terminal, arriba.
- 14.1.2 Separación de capas para Docker: orden de terminal, arriba.
- 14.2.2 GraalVM Native Image con Spring Boot 3: órdenes de terminal, arriba.
- 14.2.4 Buildpacks con Spring Boot: orden de terminal, arriba.
- 14.2.5 Configuración de la JVM para contenedores: opciones de la JVM alternativas entre sí, arriba.
- 14.6.2 Alertas y rollback: órdenes de terminal, arriba.
