package com.example.ailearning.controller;

import com.example.ailearning.application.ReceiptService;
import com.example.ailearning.domain.ReceiptParseResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReceiptController {
    private final ReceiptService service;

    public ReceiptController(ReceiptService service) {
        this.service = service;
    }

    @PostMapping("/receipt/parse")
    ReceiptParseResult parse(@RequestBody ReceiptRequest request) {
        return service.parse(request.ocrText());
    }

    record ReceiptRequest(String ocrText) {
    }
}
