// Apartado 12.2.4: Quartz Scheduler como alternativa para entornos distribuidos
package com.ejemplo.quartz;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.stereotype.Component;

@Component
public class InformeNocturnoJob
        implements Job {

    @Override
    public void execute(
            JobExecutionContext ctx)
            throws JobExecutionException {
        // lógica del informe
    }
}
