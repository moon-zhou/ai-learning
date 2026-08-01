# Business Cases 学习文档

## 学什么

业务案例用于把检索、回答、引用、置信度和安全边界组合成端到端应用。课程级客服助手不能编造答案：命中 FAQ 才回答，未命中则升级人工。

## 分层设计

- `domain`：FAQ 条目、仓储接口、支持回答结果。
- `infrastructure`：内存 FAQ 仓储，便于替换为数据库或向量库。
- `application`：`SupportAnswerService` 处理空问题策略、FAQ 命中和升级结果。

## 行为

命中 FAQ 返回答案、引用 ID 和高置信度；未命中返回 `escalated`、空引用和 0 置信度；空问题被策略守卫拒绝。

## 图例说明

```mermaid
sequenceDiagram
    participant User
    participant API
    participant Guard as 输入校验
    participant FAQ as FAQ Repository
    participant Service as Answer Service

    User->>API: 提问
    API->>Guard: 校验问题
    Guard->>Service: 合法问题
    Service->>FAQ: 检索 FAQ
    alt 命中
        FAQ-->>Service: 答案 + 引用
        Service-->>API: answer + citation + confidence
    else 未命中
        Service-->>API: 转人工建议
    end
    API-->>User: 返回结果
```

## 实际经验 Case

**售后客服自动回复**：用户问“退款多久到账”“发票在哪里开”。这些问题适合 FAQ 自动回答；但用户问“我被多扣了 3 次款怎么办”，系统不应该硬答，而应转人工。业务案例的重点是定义自动化边界：哪些问题可以自动答，哪些必须升级。

## 落地经验与坑点

- 业务案例不要一开始就追求“大而全”，先打通一个端到端闭环。
- 未命中时转人工比编造答案更可靠，也更容易被业务接受。
- 置信度和引用要一起返回，方便前端展示和人工复核。
- 业务指标要同时看自动解决率、错误回复率、转人工率和用户满意度。

## 验收方式

- FAQ 命中时带引用回答。
- 未命中时升级人工，不编造内容。
- 空问题明确失败。
