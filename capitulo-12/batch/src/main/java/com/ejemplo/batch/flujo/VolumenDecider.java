// Apartado 12.6.1: Flujo condicional entre steps
package com.ejemplo.batch.flujo;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.job.flow.FlowExecutionStatus;
import org.springframework.batch.core.job.flow.JobExecutionDecider;
import org.springframework.stereotype.Component;

@Component
public class VolumenDecider
        implements JobExecutionDecider {

    @Override
    public FlowExecutionStatus decide(
            JobExecution jobExecution,
            StepExecution stepExecution) {
        long leidos = stepExecution != null
            ? stepExecution.getReadCount()
            : 0;
        return leidos > 10_000
            ? new FlowExecutionStatus("GRANDE")
            : new FlowExecutionStatus("PEQUENO");
    }
}
