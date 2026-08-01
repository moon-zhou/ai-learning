package com.example.ailearning.infrastructure;

import com.example.ailearning.domain.ReceiptParser;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class KeyValueReceiptParser implements ReceiptParser {
    @Override
    public Map<String, String> parseFields(String ocrText) {
        if (ocrText == null || ocrText.isBlank()) {
            throw new IllegalArgumentException("ocrText must not be blank");
        }
        Map<String, String> fields = new HashMap<>();
        for (String line : ocrText.split("\\R")) {
            String[] parts = line.split(":", 2);
            if (parts.length != 2) {
                continue;
            }
            String key = parts[0].trim().toLowerCase();
            String value = parts[1].trim();
            if (!key.isBlank() && !value.isBlank()) {
                fields.put(key, value);
            }
        }
        return fields;
    }
}
