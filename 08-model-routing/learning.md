# Model Routing 学习文档

## 学什么

模型路由用于在质量、成本和延迟之间做权衡。课程级实现不只返回模型名，还要计算请求复杂度、给出路由理由、声明回退模型和成本层级。

## 分层设计

- `domain`：`RouteRequest`、`RouteDecision`、`ModelCatalog` 描述业务概念。
- `application`：`ModelRoutingService` 负责复杂度计算和路由决策。
- `controller/main`：只负责演示或 HTTP 入参转换，不包含路由规则。

## 图例说明

```mermaid
flowchart TD
    Request[任务请求] --> Complexity[复杂度计算]
    Complexity --> Risk{高风险或长上下文?}
    Risk -->|否| Small[small-model]
    Risk -->|是| Large[large-model]
    Small --> Decision[路由决策]
    Large --> Decision
    Decision --> Fallback[备用模型]
    Decision --> Cost[成本层级]
```

## 路由依据

- 输入长度和上下文负载。
- 任务类型，例如分类、分析、推理。
- 风险等级：高风险任务优先走强模型。
- 成本层级和备用模型。

## 实际经验 Case

**客服分类成本过高**：所有请求都走大模型，效果不错但成本不可控。分析后发现 70% 请求只是“退款/发票/物流”分类，小模型足够。模型路由可以把短文本低风险分类交给 small model，把长文本投诉分析和高风险问题交给 large model，同时保留 fallback。

## 落地经验与坑点

- 路由规则要可解释，否则业务方无法接受“为什么这次用了贵模型”。
- 不能只按文本长度路由，高风险任务即使短也可能需要强模型。
- 要保存路由原因，方便后续用 Eval 对比成本和质量。
- fallback 不是万能补救，失败重试也会增加延迟和成本。

## 验收方式

- 短文本低风险分类路由到 small-model。
- 长文本或高风险分析路由到 large-model，并提供 small-model 作为回退。
- 空输入明确失败。
