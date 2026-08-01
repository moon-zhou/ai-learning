package com.example.ailearning.domain;

import java.util.Map;

public interface ReceiptParser {
    Map<String, String> parseFields(String ocrText);
}
