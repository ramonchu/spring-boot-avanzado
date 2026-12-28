// Apartado 12.6.4: Lanzamiento de jobs vía REST endpoint
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.batch;

import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.support.TaskExecutorJobLauncher;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.task.SimpleAsyncTaskExecutor;

@Configuration
public class LauncherConfig {

    // --- Del libro, 12.6.4
    @Bean @Primary
    public JobLauncher asyncJobLauncher(
            JobRepository repo) throws Exception {
        var launcher =
            new TaskExecutorJobLauncher();
        launcher.setJobRepository(repo);
        launcher.setTaskExecutor(
            new SimpleAsyncTaskExecutor());
        launcher.afterPropertiesSet();
        return launcher;
    }
    // --- Fin
}
