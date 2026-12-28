// Apartado 12.6.2: Reinicio y tolerancia a fallos
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.ParseException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.dao.PessimisticLockingFailureException;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class TolerantConfig {

    // --- Del libro, 12.6.2
    @Bean
    public Step stepTolerant(
            JobRepository repo,
            PlatformTransactionManager tx,
            ItemReader<Cliente> reader,
            ItemWriter<Cliente> writer) {
        return new StepBuilder(
              "stepTolerant", repo)
          .<Cliente, Cliente>chunk(100, tx)
          .reader(reader).writer(writer)
          .faultTolerant()
          .skip(ParseException.class)
          .skipLimit(10)
          .retry(
            PessimisticLockingFailureException
              .class)
          .retryLimit(3).build();
    }
    // --- Fin

    @Bean
    Job jobTolerante(JobRepository repo, Step stepTolerant) {
        return new JobBuilder("jobTolerante", repo).start(stepTolerant).build();
    }
}
