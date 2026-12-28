# Apartado 20.3.2: Optimización de imágenes

# Etapa 1: extracción de capas
FROM eclipse-temurin:21-jre AS builder
WORKDIR /application
COPY target/*.jar app.jar
RUN java -Djarmode=tools \
    -jar app.jar extract --layers \
    --launcher --destination extracted

# Etapa 2: imagen final mínima
FROM eclipse-temurin:21-jre
WORKDIR /application

# Usuario no-root para seguridad
RUN addgroup --system app \
    && adduser --system \
       --ingroup app app
USER app

# Capas en orden de menor a mayor
# frecuencia de cambio
COPY --from=builder \
    /application/extracted/dependencies/ ./
COPY --from=builder \
    /application/extracted/spring-boot-loader/ ./
COPY --from=builder \
    /application/extracted/snapshot-dependencies/ ./
COPY --from=builder \
    /application/extracted/application/ ./

ENV JAVA_OPTS="-XX:MaxRAMPercentage=75 \
  -XX:+UseContainerSupport \
  -Djava.security.egd=file:/dev/./urandom"

EXPOSE 8080
HEALTHCHECK --interval=30s \
    --timeout=3s --retries=3 \
    CMD curl -f http://localhost:8080\
/actuator/health || exit 1

ENTRYPOINT ["sh", "-c", \
  "exec java $JAVA_OPTS org.springframework.boot.loader.launch.JarLauncher"]
