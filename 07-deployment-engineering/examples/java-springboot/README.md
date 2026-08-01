# Java/Spring Boot 示例：配置加载与健康报告

这个示例按 Spring Boot 分层组织：`controller` 暴露 `/health`，`application` 生成健康报告，`domain` 定义配置、依赖状态和 Provider 接口，`infrastructure` 适配 Spring 配置和依赖状态，`config` 负责属性绑定与错误响应。

## 行为

- 使用 Java 17、Spring Boot 3.3.2 和 JUnit 测试。
- `RuntimeConfig` 校验模型 base URL、环境名和超时时间。
- `DeploymentHealthService` 根据依赖状态输出 `up` 或 `degraded`。
- safe config 展示可诊断配置，但 API Key 只显示 `[REDACTED]` 或 `[NOT_SET]`。

## 运行

```bash
mvn test
AI_MODEL_BASE_URL=https://models.internal mvn spring-boot:run
```

## 实际业务场景

适合模拟“Spring Boot AI 服务健康检查”：发布到测试环境后，通过 `/health` 判断模型 API、向量库等依赖是否可用，避免服务存活但业务不可用。

Spring 属性名为 `ai.model.base-url`、`ai.model.environment-name`、`ai.model.request-timeout-seconds`、`ai.model.api-key`。
