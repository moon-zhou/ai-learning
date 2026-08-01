package com.example.ailearning.config;

import com.example.ailearning.domain.ModelCatalog;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelRoutingConfig {
    @Bean
    ModelCatalog modelCatalog() {
        return ModelCatalog.defaults();
    }
}
