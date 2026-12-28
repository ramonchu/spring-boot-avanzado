// Añadido: un flujo que usa VolumenDecider.
package com.ejemplo.batch.flujo;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VolumenConfig {

    @Bean
    Job jobPorVolumen(JobRepository repo, Step leerFichero, VolumenDecider decider,
            Step transformar, Step stepMaestro) {
        return new JobBuilder("jobPorVolumen", repo)
            .start(leerFichero)
            .next(decider).on("GRANDE").to(stepMaestro)
            .from(decider).on("PEQUENO").to(transformar)
            .end().build();
    }
}
