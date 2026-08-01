package com.example.ailearning.controller;

import com.example.ailearning.application.TravelAgentService;
import com.example.ailearning.domain.AgentResult;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/agent")
public class AgentController {
    private final TravelAgentService travelAgentService;

    public AgentController(TravelAgentService travelAgentService) {
        this.travelAgentService = travelAgentService;
    }

    @GetMapping("/travel")
    public AgentResult travel(@RequestParam String city) {
        try {
            return travelAgentService.recommend(city);
        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage(), exception);
        }
    }
}
