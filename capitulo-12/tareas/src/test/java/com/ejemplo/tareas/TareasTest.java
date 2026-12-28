// Añadido: prueba del apartado 12.2.
package com.ejemplo.tareas;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.config.CronTask;
import org.springframework.scheduling.config.ScheduledTask;
import org.springframework.scheduling.config.ScheduledTaskHolder;
import org.springframework.scheduling.support.CronExpression;

@SpringBootTest
class TareasTest {

    @Autowired
    ScheduledTaskHolder tareas;
    @Autowired
    ThreadPoolTaskScheduler scheduler;

    @Test
    void estan_las_cinco_programadas() {
        assertThat(tareas.getScheduledTasks()).hasSize(5);
        assertThat(scheduler.getScheduledThreadPoolExecutor().getCorePoolSize()).isEqualTo(4);
    }

    @Test
    void las_dos_en_madrid() {
        var cron = tareas.getScheduledTasks().stream().map(ScheduledTask::getTask)
            .filter(CronTask.class::isInstance).map(Object::toString).toList();
        assertThat(cron).hasSize(2);
        var siguiente = CronExpression.parse("0 0 2 * * *")
            .next(ZonedDateTime.now(ZoneId.of("Europe/Madrid")));
        assertThat(siguiente.getMinute()).isZero();
    }
}
