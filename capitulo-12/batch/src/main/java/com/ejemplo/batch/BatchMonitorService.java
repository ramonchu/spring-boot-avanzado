// Apartado 12.7.1: JobExplorer y métricas
package com.ejemplo.batch;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.explore.JobExplorer;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class BatchMonitorService {
    private final JobExplorer explorer;
    private final MeterRegistry meters;
    public void registrar(long id) {
      var e = explorer
        .getJobExecution(id);
      if (e == null) return;
      for (var s :
          e.getStepExecutions())
        meters.counter("batch.read",
          "step", s.getStepName())
        .increment(s.getReadCount());
    }
}
