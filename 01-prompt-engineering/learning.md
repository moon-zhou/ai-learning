# Prompt Engineering 学习文档

## 学什么

Prompt Engineering 关注如何把不稳定的自然语言请求变成可复用、可验证、可维护的提示词资产。重点不是“写一句神奇提示词”，而是建立输入约束、任务边界、输出结构和失败处理。

## 核心概念

- 角色：限定模型扮演的职责，例如摘要助手、审核助手、分类器。
- 任务：明确输入、处理动作和输出目标。
- 约束：限定长度、语言、禁止事项、边界条件。
- 输出结构：优先要求 JSON、表格或固定字段，方便程序消费。
- Few-shot：用少量样例稳定模型行为。

## 图例说明

```mermaid
flowchart LR
    Input[业务输入文本] --> Validate[输入校验]
    Validate --> Package[Prompt Package]
    Package --> System[System Prompt]
    Package --> User[User Prompt]
    Package --> Schema[Output Schema]
    Package --> Guardrails[Guardrails]
    System --> Model[模型调用]
    User --> Model
    Schema --> Parser[结构化解析]
    Guardrails --> Parser
```

## 可落地示例

构建一个结构化摘要器：输入一段文本，输出 `title`、`summary`、`key_points`、`risks` 四个字段。

示例不只拼接提示词，还拆成一个 `PromptPackage`：

- `system_prompt`：稳定模型角色和输出纪律。
- `user_prompt`：承载用户输入和任务描述。
- `output_schema`：定义程序可校验的 JSON 结构。
- `guardrails`：列出禁止编造、处理不确定性、必须输出 JSON 等约束。

## 实际经验 Case

**客服工单摘要**：一线客服每天处理大量用户投诉，主管需要快速看出“用户诉求、处理动作、潜在升级风险”。如果只让模型“总结一下”，输出会忽长忽短，也可能遗漏风险。更稳的做法是把 Prompt 固化为 Package：要求输出固定 JSON，并强制给出 `risks` 字段。后续系统可以直接把高风险工单推送给人工复核。

## 落地经验与坑点

- 不要只写一段自然语言 Prompt，要把角色、用户输入、输出 schema 和约束拆开维护。
- 对外部输入先做长度和空值校验，避免把异常输入直接传给模型。
- 结构化输出必须配解析和失败处理；不要假设模型永远返回合法 JSON。
- Prompt 改动要进入评测集，否则“看起来更好”的提示词可能让旧场景退化。

## 验收方式

- 输出结构固定。
- 缺失输入时给出明确错误。
- 可单独测试 schema、guardrails 和用户输入拼接。
