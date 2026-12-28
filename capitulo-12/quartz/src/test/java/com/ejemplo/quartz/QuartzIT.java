// Añadido: prueba del apartado 12.2.4.
package com.ejemplo.quartz;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.ZoneId;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.TriggerKey;
import org.quartz.listeners.JobListenerSupport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.jdbc.core.JdbcTemplate;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest
@Testcontainers
class QuartzIT {

    @Container
    @ServiceConnection
    static final PostgreSQLContainer<?> PG = new PostgreSQLContainer<>("postgres:16-alpine")
        .withInitScript("org/quartz/impl/jdbcjobstore/tables_postgres.sql");

    @Autowired
    Scheduler scheduler;
    @Autowired
    JdbcTemplate jdbc;

    @Test
    void el_trigger_queda_en_la_base_de_datos() throws Exception {
        assertThat(scheduler.getMetaData().isJobStoreClustered()).isTrue();
        var siguiente = scheduler.getTrigger(TriggerKey.triggerKey("informe-nocturno"))
            .getNextFireTime().toInstant().atZone(ZoneId.of("Europe/Madrid"));
        assertThat(siguiente.getHour()).isEqualTo(2);
        assertThat(jdbc.queryForObject("SELECT count(*) FROM qrtz_triggers", Integer.class))
            .isEqualTo(1);
    }

    @Test
    void una_instancia_ejecuta_el_job() throws Exception {
        var fin = new CompletableFuture<Object>();
        scheduler.getListenerManager().addJobListener(new JobListenerSupport() {
            @Override
            public String getName() {
                return "prueba";
            }

            @Override
            public void jobWasExecuted(JobExecutionContext ctx, JobExecutionException e) {
                fin.complete(ctx.getJobInstance());
            }
        });
        scheduler.triggerJob(JobKey.jobKey("informe-nocturno"));
        assertThat(fin.get(30, TimeUnit.SECONDS)).isInstanceOf(InformeNocturnoJob.class);
    }
}
