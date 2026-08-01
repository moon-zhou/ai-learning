# Java/Spring Boot 示例：分层模型路由

## 实际业务场景

适合模拟“模型路由 API”：业务系统提交任务类型、风险等级和文本长度，后端返回模型选择、成本层级、理由和备用模型。

结构遵循 Spring Boot 3.3.2 + Java 17：

- `domain`：`RouteRequest`、`RouteDecision`、`ModelCatalog`、`ModelProfile`。
- `application`：`ModelRoutingService` 放置业务规则。
- `controller`：`ModelRoutingController` 仅做 HTTP 适配。
- `config`：模型目录 Bean 和统一参数错误响应。

测试覆盖短分类走 small-model、长高风险分析走 large-model/fallback、空文本拒绝。

```bash
mvn test
```
