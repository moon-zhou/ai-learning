package com.example.ailearning;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.ailearning.application.RagService;
import com.example.ailearning.domain.Document;
import com.example.ailearning.domain.RagAnswer;
import com.example.ailearning.infrastructure.MemoryDocumentRepository;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class RagServiceTest {
    @Test
    void shouldAnswerWithCitationWhenDocumentMatches() {
        RagService service = new RagService(new MemoryDocumentRepository(List.of(
                new Document("rag.md", "RAG 要求答案具备可追溯引用。"),
                new Document("eval.md", "Eval 用来衡量质量和成本。")
        )));

        RagAnswer answer = service.answer("RAG");

        assertThat(answer.citation()).isEqualTo("rag.md");
        assertThat(answer.answer()).contains("可追溯引用");
    }

    @Test
    void shouldReturnUnknownWhenNoDocumentMatches() {
        RagService service = new RagService(new MemoryDocumentRepository(List.of()));

        RagAnswer answer = service.answer("不存在的问题");

        assertThat(answer.answer()).isEqualTo("不知道");
        assertThat(answer.citation()).isEmpty();
        assertThat(answer.confidence()).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    void shouldPreferDocumentWithMoreMatchedTerms() {
        RagService service = new RagService(new MemoryDocumentRepository(List.of(
                new Document("general.md", "RAG 用于问答。"),
                new Document("detail.md", "RAG 问答需要检索、引用和评测。")
        )));

        RagAnswer answer = service.answer("RAG 问答 引用 评测");

        assertThat(answer.citation()).isEqualTo("detail.md");
        assertThat(answer.confidence()).isGreaterThan(BigDecimal.valueOf(0.5));
        assertThat(answer.matchedTerms()).contains("引用");
    }
}
