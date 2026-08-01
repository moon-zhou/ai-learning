# Java/Spring Boot 示例：客服问答助手

## 实际业务场景

适合模拟“客服问答 API”：后端查询 FAQ 仓库，命中时返回答案、引用和置信度，未命中时返回升级人工的结果。

结构遵循控制器瘦身和业务逻辑下沉：

- `domain`：`FaqEntry`、`FaqRepository`、`SupportAnswer` records/interface。
- `infrastructure`：`MemoryFaqRepository` 作为可替换知识库适配器。
- `application`：`SupportAnswerService` 决定命中回答、引用、置信度或升级人工。
- `controller/config`：HTTP 入口和参数错误响应。

测试覆盖 FAQ 命中、无命中升级和空问题拒绝。

```bash
mvn test
```
