# Capítulo 20. Plataforma y operaciones distribuidas

| Apartado | Ficheros |
|---|---|
| 20.3.1 Buildpacks de Spring Boot | [`pedidos-service/pom.xml`](pedidos-service/pom.xml) |
| 20.3.2 Optimización de imágenes | [`Dockerfile`](pedidos-service/Dockerfile) |
| 20.4.1 Manifiestos para microservicios Spring | [`deployment.yml`](k8s/deployment.yml), [`hpa.yml`](k8s/hpa.yml) |
| 20.4.2 Dimensionamiento de pods: requests, limits y el HPA | [`parche-recursos.yml`](k8s/parche-recursos.yml) |
| 20.4.3 ConfigMaps, Secrets y health probes | [`configuracion.yml`](k8s/configuracion.yml), [`parche-probes.yml`](k8s/parche-probes.yml), [`pedidos-service/application.yml`](pedidos-service/src/main/resources/application.yml) |
| 20.5.1 Sealed Secrets: secretos cifrados en Git | [`sealed-secret.yml`](k8s/secretos/sealed-secret.yml) |
| 20.5.2 HashiCorp Vault: gestión centralizada de secretos | [`vault/pom.xml`](vault/pom.xml), [`vault/application.yml`](vault/src/main/resources/application.yml) |
| 20.5.3 External Secrets Operator | [`external-secret.yml`](k8s/secretos/external-secret.yml) |
| 20.5.4 Rotación automática de credenciales | [`VaultCredentialsRotator.java`](vault/src/main/java/com/empresa/pedidos/VaultCredentialsRotator.java) |
| 20.6.1 ArgoCD: despliegue continuo declarativo | [`argocd/pedidos-service.yml`](argocd/pedidos-service.yml) |
| 20.7.1 Etapa 1: Build y tests unitarios | [`.github/workflows/pedidos-service.yml`](.github/workflows/pedidos-service.yml) |
| 20.7.2 Etapa 2: Análisis de calidad y seguridad | [`.github/workflows/pedidos-service.yml`](.github/workflows/pedidos-service.yml) |
| 20.7.3 Etapa 3: Build de imagen y escaneo | [`.github/workflows/pedidos-service.yml`](.github/workflows/pedidos-service.yml) |
| 20.7.4 Etapa 4: Despliegue mediante GitOps | [`.github/workflows/pedidos-service.yml`](.github/workflows/pedidos-service.yml) |
| 20.8.1 mTLS: cifrado y autenticación mutua | [`mtls.yml`](istio/mtls.yml), [`autorizacion.yml`](istio/autorizacion.yml) |
| 20.9.2 Gestión de logs en un entorno multi-servicio | [`pedidos-service/application.yml`](pedidos-service/src/main/resources/application.yml), [`pedidos/logs/PedidoService.java`](pedidos-service/src/main/java/com/empresa/pedidos/logs/PedidoService.java) |
| 20.9.3 Trazas distribuidas con Micrometer Tracing | [`pedidos-service/pom.xml`](pedidos-service/pom.xml), [`pedidos-service/application.yml`](pedidos-service/src/main/resources/application.yml), [`pedidos/trazas/PedidoService.java`](pedidos-service/src/main/java/com/empresa/pedidos/trazas/PedidoService.java) |
| 20.9.4 Jaeger y Grafana Tempo como backends de trazas | [`collector.yml`](otel/collector.yml) |
| 20.9.5 Métricas y dashboards | [`PedidoMetrics.java`](pedidos-service/src/main/java/com/empresa/pedidos/PedidoMetrics.java) |
| 20.10.1 SLIs, SLOs y error budgets | [`pedidos-service/application.yml`](pedidos-service/src/main/resources/application.yml), [`alertas.yml`](prometheus/alertas.yml) |
| 20.10.3 Runbooks y automatización | [`reinicio-pedidos.sh`](runbooks/reinicio-pedidos.sh) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo:

```bash
./mvnw -pl capitulo-20/pedidos-service,capitulo-20/vault test
```

```bash
./mvnw -pl capitulo-20/pedidos-service package -DskipTests
java -jar capitulo-20/pedidos-service/target/cap20-pedidos-service-1.0.0.jar
curl -X POST localhost:8080/api/pedidos/1/confirmar
curl localhost:8080/actuator/prometheus | grep '^pedidos'
```

El capítulo tiene dos clases `PedidoService`: la de los logs está en el paquete `logs` y la de las trazas, en `trazas`. `vault` va en otro módulo porque su configuración solo arranca dentro de Kubernetes y con un Vault delante; su prueba simula la rotación de credenciales.

La imagen, con Buildpacks (desde Maven o, si tu proyecto usa Gradle, con `./gradlew bootBuildImage --imageName="$IMAGEN"`) o con el Dockerfile:

```bash
IMAGEN=mi-empresa/pedidos-service:1.0.0
./mvnw -pl capitulo-20/pedidos-service spring-boot:build-image \
  -Dspring-boot.build-image.imageName="$IMAGEN"
docker build -t "$IMAGEN" capitulo-20/pedidos-service
```

`kubectl kustomize capitulo-20/k8s` enseña el Deployment con los parches aplicados. Los secretos de `configuracion.yml` son los valores de ejemplo del libro; en un clúster de verdad se cifran:

```bash
kubectl create secret generic pedidos-secrets \
  --namespace produccion --dry-run=client \
  --from-literal=DB_PASSWORD=s3cret -o yaml | \
  kubeseal --controller-name=sealed-secrets \
    --controller-namespace=kube-system --format yaml > \
  pedidos-sealedsecret.yaml
```

`istio/`, `argocd/`, `otel/` y `k8s/secretos/` piden sus operadores instalados. `runbooks/reinicio-pedidos.sh` actúa sobre el clúster del contexto activo de `kubectl`.

## Lo que no está en un fichero

- 20.3.1 Buildpacks de Spring Boot: órdenes de terminal, arriba.
- 20.4.2 Dimensionamiento de pods: requests, limits y el HPA: fórmula en texto.
- 20.5.1 Sealed Secrets: secretos cifrados en Git: orden de terminal, arriba.
