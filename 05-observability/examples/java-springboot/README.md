# Java/Spring Boot 示例：Observed AI Step Runner

## 实际业务场景

适合模拟“后端 AI 调用观测”：Spring 服务包裹模型调用或工具调用，成功和失败都写入 observation，方便接入日志平台或指标看板。

本示例遵循 Java 17、Spring Boot 3.3.2 和 Maven 分层结构：

- `domain`：`Observation`、`StepStatus`、`ObservationRecorder`、`ObservationClock`。
- `application`：`ObservedStepRunnerService` 负责步骤执行、耗时计算、敏感元数据过滤和失败观测。
- `infrastructure`：`MemoryObservationRecorder`、`SystemObservationClock`，以及测试可用的 `SequenceObservationClock`。
- `controller`：`GET /observe` 仅演示调用并返回已记录观测。
- `src/test`：JUnit 覆盖成功观测、失败观测、异常重抛和敏感字段过滤。

运行：

```bash
cd 05-observability/examples/java-springboot
mvn -q -Dtest=ObservedStepRunnerServiceTest test
```
