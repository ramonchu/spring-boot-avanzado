# Capítulo 2. Configuración avanzada

| Apartado | Ficheros |
|---|---|
| 2.1.2 PropertySource y su jerarquía | [`CustomPropertyConfig.java`](src/main/java/com/ejemplo/CustomPropertyConfig.java), [`VaultPropertyLoader.java`](src/main/java/com/ejemplo/VaultPropertyLoader.java) |
| 2.2.1 Activación y composición de perfiles | [`application.yml`](src/main/resources/application.yml), [`PedidoServiceTest.java`](src/test/java/com/ejemplo/pedido/PedidoServiceTest.java) |
| 2.2.2 Configuración específica por perfil | [`application-prod.yml`](src/main/resources/application-prod.yml) |
| 2.3 Configuración en entornos cloud-native | [`deployment.yaml`](k8s/deployment.yaml) |
| 2.4.2 Validación de propiedades | [`NotificacionProperties.java`](src/main/java/com/ejemplo/NotificacionProperties.java), [`application.yml`](src/main/resources/application.yml) |
| 2.4.3 Inmutabilidad con @ConstructorBinding | [`inmutable/NotificacionProperties.java`](src/main/java/com/ejemplo/inmutable/NotificacionProperties.java) |
| 2.6.1 Anotaciones @Conditional | [`AlmacenConfig.java`](src/main/java/com/ejemplo/almacen/AlmacenConfig.java) |
| 2.6.2 Creación de condiciones personalizadas | [`DbAvailableCondition.java`](src/main/java/com/ejemplo/condicion/DbAvailableCondition.java), [`ConditionalOnDatabase.java`](src/main/java/com/ejemplo/condicion/ConditionalOnDatabase.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-02 test
```

La configuración se ve arrancando la aplicación, que activa el perfil `dev` y con él el grupo `dev-tools, h2`. El orden de prioridad del apartado 2.1 se prueba con una variable de entorno o un argumento:

```bash
./mvnw -pl capitulo-02 package -DskipTests
java -jar capitulo-02/target/capitulo-02-1.0.0.jar --spring.profiles.active=prod,h2
```

`k8s/deployment.yaml` lleva el fragmento del apartado sobre un Deployment mínimo; la imagen que nombra no existe.

## Lo que no está en un fichero

- 2.1.3 Variables de entorno y argumentos de línea de comandos: órdenes de terminal, arriba.
- 2.4.2 Validación de propiedades: salida de ejemplo.
