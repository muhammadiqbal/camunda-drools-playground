package com.example.demo.camunda;

import org.camunda.bpm.spring.boot.starter.configuration.impl.DefaultMetricsConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class DisableCamundaMetricsConfig {

    @Bean
    @Primary
    public DefaultMetricsConfiguration camundaMetricsConfiguration() {
        // Override the starter's DefaultMetricsConfiguration with a safe no-op
        return new DefaultMetricsConfiguration() {
            @Override
            public void preInit(org.camunda.bpm.engine.spring.SpringProcessEngineConfiguration configuration) {
                configuration.setMetricsEnabled(false);
                configuration.setDbMetricsReporterActivate(false);
            }
        };
    }
}
