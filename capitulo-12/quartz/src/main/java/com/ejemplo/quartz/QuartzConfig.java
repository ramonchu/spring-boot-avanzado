// Apartado 12.2.4: Quartz Scheduler como alternativa para entornos distribuidos
package com.ejemplo.quartz;

import java.util.TimeZone;
import org.quartz.CronScheduleBuilder;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuartzConfig {

    @Bean
    public JobDetail informeJobDetail() {
        return JobBuilder
            .newJob(InformeNocturnoJob.class)
            .withIdentity("informe-nocturno")
            .storeDurably()
            .requestRecovery()
            .build();
    }

    @Bean
    public Trigger informeTrigger(
            JobDetail informeJobDetail) {
        return TriggerBuilder.newTrigger()
            .forJob(informeJobDetail)
            .withIdentity("informe-nocturno")
            .withSchedule(
                CronScheduleBuilder
                    .cronSchedule(
                        "0 0 2 * * ?")
                    .inTimeZone(
                        TimeZone.getTimeZone(
                            "Europe/Madrid")))
            .build();
    }
}
