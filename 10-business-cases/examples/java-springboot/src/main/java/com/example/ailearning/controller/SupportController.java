package com.example.ailearning.controller;

import com.example.ailearning.application.SupportAnswerService;
import com.example.ailearning.domain.SupportAnswer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/support")
public class SupportController {
    private final SupportAnswerService service;

    public SupportController(SupportAnswerService service) {
        this.service = service;
    }

    @GetMapping("/answer")
    SupportAnswer answer(@RequestParam String question) {
        return service.answer(question);
    }
}
