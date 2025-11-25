package com.example.guidstarter;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(GuidProperties.class)
public class GuidAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public GuidService guidService(GuidProperties properties) {
        return new GuidService(properties);
    }
}
