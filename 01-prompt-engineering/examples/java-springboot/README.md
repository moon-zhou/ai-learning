# Java/Spring Boot 示例：结构化摘要器

## 目标

提供 `/prompt/summary` 接口，按分层方式生成结构化摘要 Prompt。

## 分层设计

- `domain/SummaryPromptRequest.java`：请求模型和输入约束。
- `domain/SummaryPromptPackage.java`：Prompt Package，包含 system prompt、user prompt、schema 和 guardrails。
- `application/SummaryPromptService.java`：Prompt Package 生成用例。
- `controller/PromptController.java`：HTTP 入口和错误映射。
- `src/test/.../SummaryPromptServiceTest.java`：验证成功路径、空输入失败、schema 和 guardrails。

## 运行

```bash
mvn spring-boot:run
```

## 测试

```bash
mvn test
```

## 实际业务场景

适合模拟“客服工单摘要 API”：后端接收工单正文，生成标准 Prompt Package，再交给模型输出可被系统解析的 JSON 摘要。
