# Eval 学习文档

## 学什么

Eval 用于系统化判断 AI 应用是否变好。它不只看单次回答，而是通过样本集、确定性待测目标、评分策略和聚合报告持续比较 Prompt、模型、检索策略或 Agent 流程。

## 分层设计

- `domain`：定义 `EvaluationSample`、逐样本明细、聚合报告、`TargetAnswerer` 和 `AnswerMatcher` 抽象。
- `application`：`EvaluationRunner` / `EvaluationRunnerService` 编排批量评测，不把业务判断放在入口层。
- `infrastructure`：提供可重复测试的 deterministic answerer，模拟被评测 AI 应用。
- `controller`（Java）：只接收 HTTP 请求并委托 application service。

## 图例说明

```mermaid
flowchart TD
    Samples[评测样本集] --> Runner[Evaluation Runner]
    Runner --> Target[待测 AI 能力]
    Target --> Actual[实际答案]
    Actual --> Matcher[评分策略]
    Matcher --> Detail[逐样本结果]
    Detail --> Report[聚合报告]
    Report --> Decision{是否可发布?}
```

## 核心指标

- `total`：样本总数。
- `passed`：命中评分规则的样本数。
- `failures`：失败样本明细，包含问题、实际答案和原因。
- `passRate` / `pass_rate`：通过率。
- `details`：每条样本的实际答案、是否通过和评分原因。

## 可落地示例

示例实现一个批量评测 runner：输入样本，调用确定性 answerer，再通过 matcher 判断 expected answer 是否出现在 actual answer 中。空样本、空问题和空期望会被明确拒绝。

## 实际经验 Case

**RAG Prompt 调优回归**：团队把“制度问答”的 Prompt 改得更自然，人工看 3 个问题都不错，但上线后旧问题命中率下降。Eval 的价值就是把常见问题、边界问题、历史事故问题做成样本集，每次改 Prompt、换模型、改检索参数都跑一次，避免只凭主观感觉发布。

## 落地经验与坑点

- 样本集要包含真实失败样例，不要只放简单正例。
- 评分规则要先简单可解释，再逐步引入 LLM-as-judge。
- 评测报告要保存版本、模型、Prompt、检索参数，否则无法复盘。
- 不要只看平均分，失败明细比总分更能指导修复。

## 验收方式

- 支持多条样本批量运行。
- 输出总数、通过数、失败明细、通过率和逐样本原因。
- 单元测试覆盖通过/失败聚合以及空白输入拒绝。
