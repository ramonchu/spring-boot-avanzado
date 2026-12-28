# Capítulo 18. Microservicios con Spring Cloud

| Apartado | Ficheros |
|---|---|
| 18.3.2 Eureka Server y Client | [`eureka-server/pom.xml`](eureka-server/pom.xml), [`EurekaServerApplication.java`](eureka-server/src/main/java/com/ejemplo/eureka/EurekaServerApplication.java), [`eureka-server/application.yml`](eureka-server/src/main/resources/application.yml), [`pedidos-service/pom.xml`](pedidos-service/pom.xml), [`pedidos-service/application.yml`](pedidos-service/src/main/resources/application.yml), [`ClientConfig.java`](pedidos-service/src/main/java/com/ejemplo/pedidos/ClientConfig.java), [`InventarioClient.java`](pedidos-service/src/main/java/com/ejemplo/pedidos/InventarioClient.java) |
| 18.3.3 Alternativas: Consul y Kubernetes DNS | [`application-kubernetes.yml`](pedidos-service/src/main/resources/application-kubernetes.yml) |
| 18.4.2 Servidor de configuración | [`config-server/pom.xml`](config-server/pom.xml), [`ConfigServerApplication.java`](config-server/src/main/java/com/ejemplo/config/ConfigServerApplication.java), [`config-server/application.yml`](config-server/src/main/resources/application.yml), [`pedidos-service-produccion.yml`](config-repo/pedidos-service/pedidos-service-produccion.yml), [`pedidos-service/application.yml`](pedidos-service/src/main/resources/application.yml) |
| 18.4.3 Refresh y bus de configuración | [`PedidoConfig.java`](pedidos-service/src/main/java/com/ejemplo/pedidos/PedidoConfig.java) |
| 18.5.1 Rutas, filtros y predicados | [`gateway/application.yml`](gateway/src/main/resources/application.yml), [`CorrelationFilter.java`](gateway/src/main/java/com/ejemplo/gateway/CorrelationFilter.java) |
| 18.5.2 Rate limiting y seguridad | [`GatewaySecurityConfig.java`](gateway/src/main/java/com/ejemplo/gateway/GatewaySecurityConfig.java) |
| 18.6.2 Configuración y estados del circuit breaker | [`pedidos-service/application.yml`](pedidos-service/src/main/resources/application.yml) |
| 18.6.3 Fallback methods | [`InventarioService.java`](pedidos-service/src/main/java/com/ejemplo/pedidos/InventarioService.java) |
| 18.6.4 El patrón Bulkhead: aislar fallos para que no se propaguen | [`pedidos-service/application.yml`](pedidos-service/src/main/resources/application.yml), [`PedidoOrchestrator.java`](pedidos-service/src/main/java/com/ejemplo/pedidos/PedidoOrchestrator.java) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo, que necesitan Docker:

```bash
./mvnw -pl capitulo-18/eureka-server,capitulo-18/config-server,capitulo-18/gateway,capitulo-18/inventario-service,capitulo-18/pedidos-service verify
```

El libro no trae Compose para este capítulo. Los servicios se arrancan a mano, cada uno en su terminal y en este orden, desde `capitulo-18`. Los `application.yml` nombran las máquinas `eureka` y `config-server`; el fichero `hosts-local` hace que apunten a tu equipo sin tocar `/etc/hosts`:

```bash
./mvnw -pl capitulo-18/eureka-server,capitulo-18/config-server,capitulo-18/gateway,capitulo-18/inventario-service,capitulo-18/pedidos-service package -DskipTests
cd capitulo-18
export JAVA_TOOL_OPTIONS="-Djdk.net.hosts.file=hosts-local"
java -jar eureka-server/target/cap18-eureka-server-1.0.0.jar
CONFIG_REPO=file:config-repo java -jar config-server/target/cap18-config-server-1.0.0.jar --spring.profiles.active=native
java -jar inventario-service/target/cap18-inventario-service-1.0.0.jar
java -jar pedidos-service/target/cap18-pedidos-service-1.0.0.jar
java -jar gateway/target/cap18-gateway-1.0.0.jar
```

| Servicio | Puerto |
|---|---|
| Eureka | 8761 |
| Config Server | 8888 |
| Gateway | 8080 |
| Pedidos | 8081 |
| Inventario | 8082 |

`export` tiene que darse en cada terminal. Medio minuto después de arrancar el último, cuando Eureka ha repartido el registro:

```bash
curl localhost:8081/api/pedidos/stock/1
curl localhost:8081/api/pedidos/max-lineas
```

El perfil `native` lee la configuración de `config-repo/`; sin él, el Config Server la busca en el repositorio de git del libro, que es un nombre de ejemplo. El gateway valida JWT, así que sin un servidor de autorización responde 401; sus pruebas firman sus propios tokens.

## Lo que no está en un fichero

- 18.2.4 Estrategias de descomposición: ficha descriptiva de los servicios; no es configuración de ninguna herramienta.
- 18.6.1 Los estados del circuit breaker: Closed, Open, Half-Open: esquema.
