// Apartado 12.6.4: Lanzamiento de jobs vía REST endpoint
package com.ejemplo.batch;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/batch")
@RequiredArgsConstructor
public class BatchController {

    private final JobLauncher launcher;
    private final Job importJob;

    @PostMapping("/importar-clientes")
    public ResponseEntity<String>
            lanzar(
            @RequestParam String fichero)
            throws Exception {
        JobParameters params =
            new JobParametersBuilder()
                .addString("fichero", fichero)
                .addLong("timestamp",
                    System.currentTimeMillis())
                .toJobParameters();

        JobExecution exec =
            launcher.run(importJob, params);

        return ResponseEntity.accepted()
            .body("Job lanzado: "
                + exec.getId());
    }
}
