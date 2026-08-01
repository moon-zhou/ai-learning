package com.example.ailearning.domain;

import java.util.List;

public record ReceiptParseResult(Receipt receipt, boolean valid, double confidence, List<String> missingFields) {
}
