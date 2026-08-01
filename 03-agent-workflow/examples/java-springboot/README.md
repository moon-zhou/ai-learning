# Java/Spring Boot 示例：最小 Agent Workflow

## 目标

提供 `/agent/travel` 接口，按计划、工具调用、轨迹记录、结果生成的流程实现出行建议 Agent。

## 分层设计

- `domain/AgentResult.java`：Agent 输出模型。
- `domain/ToolTrace.java`：工具调用轨迹，包含状态和尝试次数。
- `domain/WeatherTool.java`：天气工具接口。
- `application/TravelAgentService.java`：Agent 编排用例，包含一次失败重试。
- `infrastructure/StaticWeatherTool.java`：静态天气工具实现。
- `controller/AgentController.java`：HTTP 入口。
- `src/test/.../TravelAgentServiceTest.java`：验证计划、工具调用、输入校验和失败重试。

## 运行

```bash
mvn spring-boot:run
```

## 测试

```bash
mvn test
```

## 实际业务场景

适合模拟“出行建议 Agent API”：后端编排天气工具调用、失败重试和轨迹返回，前端可以展示 Agent 执行过程而不是只展示最终答案。
