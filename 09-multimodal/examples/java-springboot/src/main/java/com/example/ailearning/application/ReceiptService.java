package com.example.ailearning.application;

import com.example.ailearning.domain.Receipt;
import com.example.ailearning.domain.ReceiptParseResult;
import com.example.ailearning.domain.ReceiptParser;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ReceiptService {
    private static final List<String> REQUIRED_FIELDS = List.of("merchant", "date", "amount");

    private final ReceiptParser parser;

    public ReceiptService(ReceiptParser parser) {
        this.parser = parser;
    }

    public ReceiptParseResult parse(String ocrText) {
        Map<String, String> fields = parser.parseFields(ocrText);
        List<String> missing = REQUIRED_FIELDS.stream()
                .filter(field -> !fields.containsKey(field) || fields.get(field).isBlank())
                .toList();
        if (!missing.isEmpty()) {
            throw new IllegalArgumentException("missing required receipt fields: " + String.join(", ", missing));
        }
        Receipt receipt = new Receipt(
                fields.get("merchant"),
                fields.get("date"),
                normalizeAmount(fields.get("amount")),
                fields.getOrDefault("currency", "CNY").toUpperCase()
        );
        double confidence = Math.min(0.75 + fields.size() * 0.05, 0.95);
        return new ReceiptParseResult(receipt, true, confidence, List.of());
    }

    private String normalizeAmount(String amount) {
        try {
            return new BigDecimal(amount).setScale(2, RoundingMode.HALF_UP).toPlainString();
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("amount must be a valid decimal");
        }
    }
}
