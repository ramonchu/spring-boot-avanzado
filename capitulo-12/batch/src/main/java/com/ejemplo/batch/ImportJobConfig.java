// Apartado 12.4.2: Arquitectura de un Job
package com.ejemplo.batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class ImportJobConfig {
    @Bean
    public Job importJob(
            JobRepository repo,
            Step leerFichero) {
        return new JobBuilder(
            "importJob", repo)
          .start(leerFichero).build();
    }
    @Bean
    public Step leerFichero(
            JobRepository repo,
            PlatformTransactionManager tx,
            ItemReader<Cliente> reader,
            ItemWriter<Cliente> writer) {
        return new StepBuilder(
            "leerFichero", repo)
          .<Cliente, Cliente>chunk(100, tx)
          .reader(reader)
          .writer(writer).build();
    }
}
