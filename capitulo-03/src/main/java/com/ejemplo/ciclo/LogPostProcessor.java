// Apartado 3.8.2: BeanPostProcessor y BeanFactoryPostProcessor
package com.ejemplo.ciclo;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class LogPostProcessor
    implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(
            Object bean, String beanName) {
        if (bean.getClass()
                .isAnnotationPresent(
                    Service.class)) {
            LoggerFactory.getLogger(
                getClass())
                .info("Init: {}", beanName);
        }
        return bean;
    }
}
