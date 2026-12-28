// Apartado 12.5.1: ItemReader para ficheros y JDBC
// Apartado 12.5.2: ItemWriter para base de datos
// Añadido: lo que queda fuera de las marcas «Del libro»
package com.ejemplo.batch;

import javax.sql.DataSource;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

@Configuration
public class LecturaEscrituraConfig {

    // --- Del libro, 12.5.1
    @Bean
    @StepScope
    public FlatFileItemReader<Cliente>
            csvReader(
            @Value("#{jobParameters['fichero']}")
            String fichero) {
        var tok = new DelimitedLineTokenizer();
        tok.setNames("nombre", "email");
        var map = new BeanWrapperFieldSetMapper
            <Cliente>();
        map.setTargetType(Cliente.class);
        var lm = new DefaultLineMapper
            <Cliente>();
        lm.setLineTokenizer(tok);
        lm.setFieldSetMapper(map);
        var r = new FlatFileItemReader
            <Cliente>();
        r.setResource(
          new FileSystemResource(fichero));
        r.setLinesToSkip(1);
        r.setLineMapper(lm);
        return r;
    }
    // --- Fin

    // --- Del libro, 12.5.2
    @Bean
    public JdbcBatchItemWriter<Cliente>
            writer(DataSource ds) {
        var w = new JdbcBatchItemWriter
            <Cliente>();
        w.setDataSource(ds);
        w.setSql("INSERT INTO clientes_proc "
          + "(nombre, email) "
          + "VALUES (:nombre, :email)");
        w.setItemSqlParameterSourceProvider(
          new BeanPropertyItemSqlParameterSourceProvider<>());
        return w;
    }
    // --- Fin
}
