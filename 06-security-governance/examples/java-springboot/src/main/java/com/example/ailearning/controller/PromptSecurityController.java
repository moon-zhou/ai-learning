package com.example.ailearning.controller;

import com.example.ailearning.application.PromptSecurityService;
import com.example.ailearning.domain.PromptSecurityDecision;
import com.example.ailearning.domain.PromptSecurityRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PromptSecurityController {
    private final PromptSecurityService promptSecurityService;

    public PromptSecurityController(PromptSecurityService promptSecurityService) {
        this.promptSecurityService = promptSecurityService;
    }

    @PostMapping("/guard")
    public PromptSecurityDecision guard(@RequestBody PromptSecurityRequest request) {
        return promptSecurityService.review(request);
    }
}
