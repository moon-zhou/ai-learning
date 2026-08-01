package com.example.ailearning.application;

import com.example.ailearning.domain.FaqRepository;
import com.example.ailearning.domain.SupportAnswer;
import org.springframework.stereotype.Service;

@Service
public class SupportAnswerService {
    private final FaqRepository faqRepository;

    public SupportAnswerService(FaqRepository faqRepository) {
        this.faqRepository = faqRepository;
    }

    public SupportAnswer answer(String question) {
        if (question == null || question.isBlank()) {
            throw new IllegalArgumentException("question must not be blank");
        }
        String normalizedQuestion = question.trim();
        return faqRepository.findMatch(normalizedQuestion)
                .map(entry -> new SupportAnswer("answered", entry.answer(), entry.id(), 0.9))
                .orElseGet(() -> new SupportAnswer("escalated", "暂未找到相关知识，请转人工。", "", 0.0));
    }
}
