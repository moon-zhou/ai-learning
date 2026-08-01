# Agent Workflow 学习文档

## 学什么

Agent Workflow 关注如何让模型围绕目标进行计划、调用工具、观察结果并继续执行。MCP 可以放在这个阶段学习：它解决 Agent 如何标准化调用外部工具和资源的问题。

## 核心概念

- Plan：把目标拆成可执行步骤。
- Tool：封装外部能力，例如搜索、计算、读文件、调用 API。
- Observation：工具返回结果后进入下一步判断。
- Retry：失败时按策略重试或降级。
- Trace：保存完整执行轨迹。

## 图例说明

```mermaid
sequenceDiagram
    participant User
    participant Agent
    participant Tool
    participant Trace

    User->>Agent: 提交目标
    Agent->>Agent: 生成计划
    Agent->>Tool: 调用工具
    alt 工具成功
        Tool-->>Agent: 返回结果
        Agent->>Trace: 记录 success
    else 工具临时失败
        Tool-->>Agent: 返回错误
        Agent->>Trace: 记录 failed
        Agent->>Tool: 重试一次
        Tool-->>Agent: 返回结果
    end
    Agent-->>User: 返回最终答案和轨迹
```

## 可落地示例

做一个任务代理：输入“查询天气并生成出行建议”，代理先规划，再调用天气工具，最后生成建议。

示例包含工具调用轨迹和一次重试：

- 计划步骤固定为“理解目标 → 查询天气 → 生成出行建议”。
- 每次工具调用记录 `tool`、`input`、`output`、`status`、`attempt`。
- 工具临时失败时重试一次，并保留失败轨迹。
- 第二次成功后继续生成最终建议。

## 实际经验 Case

**运营日报代理**：每天早上自动拉取销售数据、异常订单、客服投诉，再生成日报。这个流程看起来像“让 AI 写报告”，实际关键是 Agent 能否可靠调用多个工具，并在某个工具失败时保留轨迹、重试或降级。没有 trace 的 Agent 很难排查问题：日报错了，不知道是数据没拉到、工具超时，还是模型总结错。

## 落地经验与坑点

- Agent 不应无限重试；每个工具要有最大尝试次数和超时策略。
- 工具输出要结构化，避免模型从长文本日志中猜结果。
- 每一步都要记录 trace，包含输入摘要、状态、耗时和错误原因。
- 不要把高权限工具直接暴露给 Agent，工具调用前仍要做权限和参数校验。

## 验收方式

- 输出计划、工具调用记录和最终结果。
- 工具失败时有明确错误状态。
- 临时失败可重试，且成功和失败轨迹都可观察。
