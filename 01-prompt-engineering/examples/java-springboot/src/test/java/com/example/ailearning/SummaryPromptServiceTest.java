package com.example.ailearning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.ailearning.domain.SummaryPromptPackage;
import com.example.ailearning.application.SummaryPromptService;
import com.example.ailearning.domain.SummaryPromptRequest;
import org.junit.jupiter.api.Test;

class SummaryPromptServiceTest {
    @Test
    void shouldBuildStructuredSummaryPrompt() {
        SummaryPromptService service = new SummaryPromptService();

        String prompt = service.buildPrompt(new SummaryPromptRequest("AI 应用需要稳定输出结构。"));

        assertThat(prompt).contains("只输出 JSON", "key_points", "AI 应用需要稳定输出结构。");
    }

    @Test
    void shouldRejectBlankText() {
        SummaryPromptService service = new SummaryPromptService();

        assertThatThrownBy(() -> service.buildPrompt(new SummaryPromptRequest(" ")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldBuildPromptPackageWithSchemaAndGuardrails() {
        SummaryPromptService service = new SummaryPromptService();

        SummaryPromptPackage promptPackage = service.buildPackage(new SummaryPromptRequest("AI 应用要控制输出格式和风险。"));

        assertThat(promptPackage.name()).isEqualTo("structured-summary");
        assertThat(promptPackage.outputSchema().get("required")).asList().contains("title");
        assertThat(promptPackage.guardrails()).contains("不要编造原文不存在的信息");
        assertThat(promptPackage.userPrompt()).contains("AI 应用要控制输出格式和风险。");
    }
}
