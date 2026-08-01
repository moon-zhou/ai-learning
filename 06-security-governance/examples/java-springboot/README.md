# Java/Spring Boot 示例：Prompt 安全治理网关

这个示例按 Spring Boot 分层组织：`controller` 只处理 HTTP，`application` 包含 `PromptSecurityService`，`domain` 定义 records/interfaces，`infrastructure` 提供审计适配器，`config` 处理安全错误响应。

## 行为

- `/guard` 返回 allow/deny 决策模型，而不是只抛出字符串错误。
- 检测危险 prompt、长度边界和未授权工具。
- 返回值和审计 preview 都会脱敏 token/API key/邮箱。
- 审计事件记录决策时间、原因和工具名，不记录原始秘密。

## 运行

```bash
mvn test
mvn spring-boot:run
```

## 实际业务场景

适合模拟“企业 AI 网关接口”：后端统一执行 Prompt 策略、工具 allow-list 和审计记录，把安全控制前置到模型调用之前。
