# Apartado 14.2.3: Dockerfile multietapa

FROM eclipse-temurin:21-jdk AS build
WORKDIR /src
COPY .mvn/ .mvn/
COPY pom.xml mvnw ./
COPY src src
RUN ./mvnw package -DskipTests \
  && java -Djarmode=layertools \
     -jar target/*.jar extract \
     --destination /layers

FROM eclipse-temurin:21-jre
RUN useradd -r app
WORKDIR /app
COPY --from=build /layers/dependencies/ ./
COPY --from=build /layers/spring-boot-loader/ ./
COPY --from=build \
  /layers/snapshot-dependencies/ ./
COPY --from=build /layers/application/ ./
USER app
EXPOSE 8080
ENTRYPOINT ["java", \
  "org.springframework.boot.loader\
.launch.JarLauncher"]
