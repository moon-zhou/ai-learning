package com.example.ailearning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.ailearning.application.ReceiptService;
import com.example.ailearning.domain.ReceiptParseResult;
import com.example.ailearning.infrastructure.KeyValueReceiptParser;
import org.junit.jupiter.api.Test;

class ReceiptServiceTest {
    @Test
    void shouldParseReceiptWithNormalizedFields() {
        ReceiptService service = new ReceiptService(new KeyValueReceiptParser());

        ReceiptParseResult result = service.parse("merchant: Coffee Shop\ndate: 2026-07-31\namount: 28.50\ncurrency: cny");

        assertThat(result.receipt().merchant()).isEqualTo("Coffee Shop");
        assertThat(result.receipt().date()).isEqualTo("2026-07-31");
        assertThat(result.receipt().amount()).isEqualTo("28.50");
        assertThat(result.receipt().currency()).isEqualTo("CNY");
        assertThat(result.valid()).isTrue();
        assertThat(result.confidence()).isGreaterThanOrEqualTo(0.9);
    }

    @Test
    void shouldRejectReceiptMissingAmount() {
        ReceiptService service = new ReceiptService(new KeyValueReceiptParser());

        assertThatThrownBy(() -> service.parse("merchant: Coffee Shop\ndate: 2026-07-31"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("missing required receipt fields: amount");
    }
}
