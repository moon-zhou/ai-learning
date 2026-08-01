package com.example.ailearning.application;

import com.example.ailearning.domain.SummaryPromptRequest;
import com.example.ailearning.domain.SummaryPromptPackage;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class SummaryPromptService {
    public String buildPrompt(SummaryPromptRequest request) {
        SummaryPromptPackage promptPackage = buildPackage(request);
        return promptPackage.systemPrompt() + "\n\n" + promptPackage.userPrompt();
    }

    public SummaryPromptPackage buildPackage(SummaryPromptRequest request) {
        String text = request.normalizedText();
        String systemPrompt = "你是结构化摘要助手。请严格按 schema 输出，不要输出 markdown。";
        String userPrompt = """
                请只输出 JSON：
                {
                  "title": "不超过20字",
                  "summary": "不超过80字",
                  "key_points": ["要点1", "要点2"],
                  "risks": ["风险1"]
                }

                文本：
                %s
                """.formatted(text);
        return new SummaryPromptPackage(
                "structured-summary",
                systemPrompt,
                userPrompt,
                Map.of(
                        "type", "object",
                        "required", List.of("title", "summary", "key_points", "risks"),
                        "properties", Map.of(
                                "title", Map.of("type", "string", "maxLength", 20),
                                "summary", Map.of("type", "string", "maxLength", 80),
                                "key_points", Map.of("type", "array"),
                                "risks", Map.of("type", "array")
                        )
                ),
                List.of("不要编造原文不存在的信息", "无法判断时在 risks 中说明不确定性", "输出必须是可解析 JSON")
        );
    }
}
