package com.example.ailearning.controller;

import com.example.ailearning.application.SummaryPromptService;
import com.example.ailearning.domain.SummaryPromptRequest;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/prompt")
public class PromptController {
    private final SummaryPromptService summaryPromptService;

    public PromptController(SummaryPromptService summaryPromptService) {
        this.summaryPromptService = summaryPromptService;
    }

    @PostMapping("/summary")
    public Map<String, String> summary(@RequestBody SummaryPromptRequest request) {
        try {
            return Map.of("prompt", summaryPromptService.buildPrompt(request));
        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage(), exception);
        }
    }
}
