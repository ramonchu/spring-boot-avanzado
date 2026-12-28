// Apartado 12.6.3: Particionamiento para procesamiento paralelo
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.batch.particion;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.partition.support.Partitioner;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@Slf4j
public class ParticionConfig {

    // --- Del libro, 12.6.3
    @Bean
    public Step stepMaestro(
            JobRepository repo,
            Step stepEsclavo,
            Partitioner partitioner) {
        return new StepBuilder(
              "maestro", repo)
          .partitioner(stepEsclavo.getName(),
              partitioner)
          .step(stepEsclavo)
          .gridSize(4)    // 4 particiones en paralelo
          .taskExecutor(
              new SimpleAsyncTaskExecutor())
          .build();
    }
    // --- Fin

    // Cada partición recibe su rango en el contexto del step
    @Bean
    Step stepEsclavo(JobRepository repo, PlatformTransactionManager tx) {
        return new StepBuilder("esclavo", repo).tasklet((contribucion, contexto) -> {
            var rango = contexto.getStepContext().getStepExecutionContext();
            log.info("Registros {} a {}", rango.get("desde"), rango.get("hasta"));
            return RepeatStatus.FINISHED;
        }, tx).build();
    }

    @Bean
    Job jobParticionado(JobRepository repo, Step stepMaestro) {
        return new JobBuilder("jobParticionado", repo).start(stepMaestro).build();
    }
}
