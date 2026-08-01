package com.example.ailearning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.ailearning.application.SupportAnswerService;
import com.example.ailearning.domain.SupportAnswer;
import com.example.ailearning.infrastructure.MemoryFaqRepository;
import org.junit.jupiter.api.Test;

class SupportAnswerServiceTest {
    @Test
    void shouldAnswerFaqHitWithCitationAndConfidence() {
        SupportAnswerService service = new SupportAnswerService(MemoryFaqRepository.defaults());

        SupportAnswer answer = service.answer("如何申请退款？");

        assertThat(answer.status()).isEqualTo("answered");
        assertThat(answer.answer()).contains("7 天内");
        assertThat(answer.citation()).isEqualTo("FAQ-REFUND");
        assertThat(answer.confidence()).isGreaterThanOrEqualTo(0.85);
    }

    @Test
    void shouldEscalateWhenNoFaqMatches() {
        SupportAnswerService service = new SupportAnswerService(MemoryFaqRepository.defaults());

        SupportAnswer answer = service.answer("能否帮我修改收货地址？");

        assertThat(answer.status()).isEqualTo("escalated");
        assertThat(answer.answer()).contains("转人工");
        assertThat(answer.citation()).isBlank();
        assertThat(answer.confidence()).isZero();
    }

    @Test
    void shouldRejectBlankQuestion() {
        SupportAnswerService service = new SupportAnswerService(MemoryFaqRepository.defaults());

        assertThatThrownBy(() -> service.answer(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("question must not be blank");
    }
}
