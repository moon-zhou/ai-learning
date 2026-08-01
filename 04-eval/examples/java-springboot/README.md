# Java/Spring Boot 示例：分层批量评测

## 实际业务场景

适合模拟“评测服务接口”：CI 或发布流程调用评测 API，拿到通过率、失败样本和原因，用作是否允许发布的质量门禁。

本示例遵循 Java 17、Spring Boot 3.3.2 和 Maven 分层结构：

- `domain`：`EvaluationSample`、`EvaluationReport`、逐样本 detail、`TargetAnswerer`、`AnswerMatcher`。
- `application`：`EvaluationRunnerService` 编排 answerer 调用、matcher 评分和聚合统计。
- `infrastructure`：`DeterministicAnswerer` 提供可重复的待测目标。
- `config`：装配 matcher 和 answerer。
- `controller`：`POST /eval` 仅处理 HTTP 边界并委托 service。
- `src/test`：JUnit 覆盖通过/失败聚合以及空白输入拒绝。

运行：

```bash
cd 04-eval/examples/java-springboot
mvn -q -Dtest=EvaluationRunnerServiceTest test
```
