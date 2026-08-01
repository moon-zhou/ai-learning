# Observability 学习文档

## 学什么

AI 可观测性关注调用链路、模型步骤、耗时、状态、错误和安全元数据。没有可观测性，就无法判断 AI 应用为什么慢、为什么贵、为什么错。

## 分层设计

- `domain`：定义 `Observation`、`StepStatus`、`ObservationRecorder` 和 clock/timer 抽象。
- `application`：observed step runner 包装 AI 步骤，记录成功或失败观测并重新抛出业务异常。
- `infrastructure`：内存 recorder 和可替换 clock，便于测试与课程演示。
- `controller`（Java）：只演示调用，不承载观测业务逻辑。

## 核心字段

- `trace_id` / `traceId`：一次请求的链路标识。
- `step_name` / `stepName`：执行阶段，例如 retrieve、generate、tool_call。
- `status`：success / failed。
- `latency_ms` / `latencyMs`：步骤耗时。
- `metadata`：只保留安全元数据，例如模型名；过滤 prompt、payload、token、secret、password、input/output 等敏感字段。
- `error_message` / `errorMessage`：失败原因，不吞掉异常。

## 图例说明

```mermaid
sequenceDiagram
    participant API
    participant Observer
    participant Step as AI Step
    participant Recorder

    API->>Observer: run traceId + stepName
    Observer->>Step: 执行业务步骤
    alt 成功
        Step-->>Observer: 返回结果
        Observer->>Recorder: status=success latency metadata
    else 失败
        Step-->>Observer: 抛出错误
        Observer->>Recorder: status=failed errorType
    end
    Observer-->>API: 返回结果或错误
```

## 可落地示例

示例实现一个 observed AI step runner：成功时记录 trace、步骤名、耗时和安全元数据；失败时记录失败观测并重新抛出异常，方便上层按原错误处理。

## 实际经验 Case

**AI 调用变慢排查**：用户反馈“知识库问答今天特别慢”。如果没有 trace，只能猜是模型慢、检索慢还是网络慢。可观测性要求每个步骤都有耗时和状态：retrieve 30ms、rerank 800ms、generate 12s。这样才能定位瓶颈，而不是盲目换模型。

## 落地经验与坑点

- 日志不要记录完整 Prompt、用户隐私、token 或 API Key。
- trace id 要贯穿检索、工具调用、模型调用和后处理。
- 失败也要记录 observation，否则错误路径不可见。
- 成本字段要尽早接入，很多 AI 应用的问题不是不能用，而是不可控地贵。

## 验收方式

- 成功和失败都能记录。
- 日志/观测不包含 token、密钥、prompt 或敏感原文。
- 单元测试覆盖成功观测、失败观测和耗时计算。
