// Apartado 12.3.1: @Async y configuración del executor
package com.ejemplo.asincrono;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration @EnableAsync
public class AsyncConfig {
    @Bean
    public TaskExecutor taskExecutor() {
        var e =
            new ThreadPoolTaskExecutor();
        e.setCorePoolSize(4);
        e.setMaxPoolSize(8);
        e.setQueueCapacity(100);
        e.setThreadNamePrefix("async-");
        e.initialize();
        return e;
    }
}
