// Apartado 12.6.1: Flujo condicional entre steps
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.batch.flujo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@Slf4j
public class CondicionalConfig {

    // --- Del libro, 12.6.1
    @Bean
    public Job jobCondicional(
            JobRepository repo, Step extraer,
            Step transformar, Step error) {
        return new JobBuilder(
              "jobCondicional", repo)
          .start(extraer)
            .on("COMPLETED").to(transformar)
          .from(extraer)
            .on("FAILED").to(error)
          .end().build();
    }
    // --- Fin

    // Falla si el job se lanza con el parámetro fallar
    @Bean
    Step extraer(JobRepository repo, PlatformTransactionManager tx) {
        return new StepBuilder("extraer", repo).tasklet((contribucion, contexto) -> {
            if (contexto.getStepContext().getJobParameters().containsKey("fallar")) {
                throw new IllegalStateException("No hay datos");
            }
            return RepeatStatus.FINISHED;
        }, tx).build();
    }

    @Bean
    Step transformar(JobRepository repo, PlatformTransactionManager tx) {
        return paso("transformar", repo, tx);
    }

    @Bean
    Step error(JobRepository repo, PlatformTransactionManager tx) {
        return paso("error", repo, tx);
    }

    private Step paso(String nombre, JobRepository repo, PlatformTransactionManager tx) {
        return new StepBuilder(nombre, repo).tasklet((contribucion, contexto) -> {
            log.info("Paso {}", nombre);
            return RepeatStatus.FINISHED;
        }, tx).build();
    }
}
