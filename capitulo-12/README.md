# Capítulo 12. Tareas programadas y batch

| Apartado | Ficheros |
|---|---|
| 12.2.1 Configuración y expresiones cron | [`SchedulingConfig.java`](tareas/src/main/java/com/ejemplo/tareas/SchedulingConfig.java), [`InformeNocturno.java`](tareas/src/main/java/com/ejemplo/tareas/InformeNocturno.java) |
| 12.2.2 Gestión de zonas horarias en expresiones cron | [`InformeMadrid.java`](tareas/src/main/java/com/ejemplo/tareas/InformeMadrid.java) |
| 12.2.3 Tasa fija y retraso fijo | [`TareasPeriodicas.java`](tareas/src/main/java/com/ejemplo/tareas/TareasPeriodicas.java), [`tareas/application.yml`](tareas/src/main/resources/application.yml) |
| 12.2.4 Quartz Scheduler como alternativa para entornos distribuidos | [`pom.xml`](quartz/pom.xml), [`quartz/application.yml`](quartz/src/main/resources/application.yml), [`InformeNocturnoJob.java`](quartz/src/main/java/com/ejemplo/quartz/InformeNocturnoJob.java), [`QuartzConfig.java`](quartz/src/main/java/com/ejemplo/quartz/QuartzConfig.java) |
| 12.3.1 @Async y configuración del executor | [`asincrono/AsyncConfig.java`](tareas/src/main/java/com/ejemplo/asincrono/AsyncConfig.java), [`ReportService.java`](tareas/src/main/java/com/ejemplo/asincrono/ReportService.java) |
| 12.3.2 Manejo de excepciones asíncronas | [`excepciones/AsyncConfig.java`](tareas/src/main/java/com/ejemplo/excepciones/AsyncConfig.java), [`PedidoService.java`](tareas/src/main/java/com/ejemplo/asincrono/PedidoService.java) |
| 12.4.2 Arquitectura de un Job | [`ImportJobConfig.java`](batch/src/main/java/com/ejemplo/batch/ImportJobConfig.java) |
| 12.4.3 Configuración del repositorio de metadatos | [`batch/application.yml`](batch/src/main/resources/application.yml) |
| 12.5.1 ItemReader para ficheros y JDBC | [`LecturaEscrituraConfig.java`](batch/src/main/java/com/ejemplo/batch/LecturaEscrituraConfig.java) |
| 12.5.2 ItemWriter para base de datos | [`LecturaEscrituraConfig.java`](batch/src/main/java/com/ejemplo/batch/LecturaEscrituraConfig.java) |
| 12.6.1 Flujo condicional entre steps | [`CondicionalConfig.java`](batch/src/main/java/com/ejemplo/batch/flujo/CondicionalConfig.java), [`VolumenDecider.java`](batch/src/main/java/com/ejemplo/batch/flujo/VolumenDecider.java) |
| 12.6.2 Reinicio y tolerancia a fallos | [`TolerantConfig.java`](batch/src/main/java/com/ejemplo/batch/TolerantConfig.java) |
| 12.6.3 Particionamiento para procesamiento paralelo | [`ParticionConfig.java`](batch/src/main/java/com/ejemplo/batch/particion/ParticionConfig.java), [`RangoPartitioner.java`](batch/src/main/java/com/ejemplo/batch/particion/RangoPartitioner.java) |
| 12.6.4 Lanzamiento de jobs vía REST endpoint | [`BatchController.java`](batch/src/main/java/com/ejemplo/batch/BatchController.java), [`batch/application.yml`](batch/src/main/resources/application.yml), [`LauncherConfig.java`](batch/src/main/java/com/ejemplo/batch/LauncherConfig.java) |
| 12.7.1 JobExplorer y métricas | [`BatchMonitorService.java`](batch/src/main/java/com/ejemplo/batch/BatchMonitorService.java) |
| 12.7.2 Integración con Actuator | [`batch/application.yml`](batch/src/main/resources/application.yml) |

## Cómo se ejecuta

Las órdenes se dan desde la raíz del repositorio, salvo que se indique otra carpeta. Las pruebas del capítulo, que necesitan Docker:

```bash
./mvnw -pl capitulo-12/tareas,capitulo-12/quartz,capitulo-12/batch verify
```

Un módulo por apartado: `tareas` (`@Scheduled` y `@Async`), `quartz` y `batch`. El de Spring Batch se lanza así:

```bash
./mvnw -pl capitulo-12/batch package -DskipTests
cd capitulo-12/batch
java -jar target/batch-1.0.0.jar
curl -X POST 'localhost:8080/api/batch/importar-clientes?fichero=datos/clientes.csv'
```

`quartz` guarda sus tareas en PostgreSQL y espera encontrar creadas las tablas, porque el libro pone `initialize-schema: never`. El guion que las crea, `tables_postgres.sql`, va dentro del `jar` de Quartz; la prueba lo aplica a un PostgreSQL de Testcontainers.
