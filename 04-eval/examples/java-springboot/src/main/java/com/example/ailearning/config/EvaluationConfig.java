package com.example.ailearning.config;

import com.example.ailearning.domain.AnswerMatcher;
import com.example.ailearning.domain.ContainsTextMatcher;
import com.example.ailearning.domain.TargetAnswerer;
import com.example.ailearning.infrastructure.DeterministicAnswerer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EvaluationConfig {
    @Bean
    public TargetAnswerer targetAnswerer() {
        return new DeterministicAnswerer();
    }

    @Bean
    public AnswerMatcher answerMatcher() {
        return new ContainsTextMatcher();
    }
}
