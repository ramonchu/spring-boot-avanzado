// Añadido: prueba de los apartados 12.4 a 12.6.
package com.ejemplo.batch;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import io.micrometer.core.instrument.MeterRegistry;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.explore.JobExplorer;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class BatchTest {

    @Autowired
    MockMvc mvc;
    @Autowired
    JobLauncher launcher;
    @Autowired
    JobExplorer explorer;
    @Autowired
    BatchMonitorService monitor;
    @Autowired
    MeterRegistry meters;
    @Autowired
    JdbcTemplate jdbc;
    @Autowired
    Map<String, Job> jobs;

    JobExecution lanzar(String job, String... parametros) throws Exception {
        var p = new JobParametersBuilder().addLong("momento", System.nanoTime());
        for (int i = 0; i < parametros.length; i += 2) {
            p.addString(parametros[i], parametros[i + 1]);
        }
        return fin(launcher.run(jobs.get(job), p.toJobParameters()).getId());
    }

    JobExecution fin(long id) {
        await().atMost(Duration.ofSeconds(20))
            .until(() -> !explorer.getJobExecution(id).isRunning());
        return explorer.getJobExecution(id);
    }

    @Test
    void importar_desde_la_api() throws Exception {
        var cuerpo = mvc.perform(post("/api/batch/importar-clientes")
                .param("fichero", "datos/clientes.csv"))
            .andExpect(status().isAccepted())
            .andReturn().getResponse().getContentAsString();
        long id = Long.parseLong(cuerpo.replace("Job lanzado: ", ""));
        assertThat(fin(id).getExitStatus()).isEqualTo(ExitStatus.COMPLETED);
        assertThat(jdbc.queryForList("SELECT email FROM clientes_proc WHERE nombre = 'Ana'"))
            .isNotEmpty();
        monitor.registrar(id);
        assertThat(meters.get("batch.read").tag("step", "leerFichero").counter().count())
            .isEqualTo(3);
        mvc.perform(get("/actuator/metrics/spring.batch.job")).andExpect(status().isOk());
    }

    @Test
    void los_dos_caminos_del_flujo() throws Exception {
        assertThat(pasos(lanzar("jobCondicional"))).containsExactlyInAnyOrder(
            "extraer", "transformar");
        assertThat(pasos(lanzar("jobCondicional", "fallar", "si"))).containsExactlyInAnyOrder(
            "extraer", "error");
        assertThat(pasos(lanzar("jobPorVolumen", "fichero", "datos/clientes.csv")))
            .containsExactlyInAnyOrder("leerFichero", "transformar");
    }

    @Test
    void omite_las_lineas_mal_formadas(@TempDir Path dir) throws Exception {
        var csv = Files.writeString(dir.resolve("mal.csv"),
            "nombre,email\nAna,ana@example.com\nsin email\nEva,eva@example.com\n");
        var paso = lanzar("jobTolerante", "fichero", csv.toString())
            .getStepExecutions().iterator().next();
        assertThat(paso.getReadSkipCount()).isEqualTo(1);
        assertThat(paso.getWriteCount()).isEqualTo(2);
    }

    @Test
    void cuatro_particiones(CapturedOutput salida) throws Exception {
        assertThat(lanzar("jobParticionado").getStepExecutions()).hasSize(5);
        assertThat(salida).contains("Registros 0 a 249", "Registros 750 a 1001");
    }

    private static List<String> pasos(JobExecution e) {
        return e.getStepExecutions().stream().map(StepExecution::getStepName).toList();
    }
}
