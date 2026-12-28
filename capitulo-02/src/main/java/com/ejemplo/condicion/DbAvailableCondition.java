// Apartado 2.6.2: Creación de condiciones personalizadas
package com.ejemplo.condicion;

import java.sql.Connection;
import java.sql.DriverManager;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.env.Environment;
import org.springframework.core.type.AnnotatedTypeMetadata;

public class DbAvailableCondition
    implements Condition {

    @Override
    public boolean matches(
            ConditionContext ctx,
            AnnotatedTypeMetadata meta) {
        String ds = "spring.datasource.";
        Environment env =
            ctx.getEnvironment();
        String url =
            env.getProperty(ds + "url");
        if (url == null) return false;
        try (Connection c = DriverManager
                .getConnection(url,
                    env.getProperty(
                        ds + "username"),
                    env.getProperty(
                        ds + "password"))) {
            return c.isValid(2);
        } catch (Exception e) {
            return false;
        }
    }
}
