# Python 示例：结构化摘要器

## 目标

用分层方式实现一个结构化摘要 Prompt 生成器。入口只负责演示，业务规则放在领域和应用层。

## 分层设计

- `domain/summary.py`：定义摘要请求和输入约束。
- `domain/summary.py`：定义 `SummaryPromptPackage`，包含 system prompt、user prompt、schema 和 guardrails。
- `application/summary_service.py`：生成结构化摘要 Prompt Package。
- `main.py`：CLI 演示入口。
- `tests/test_summary_prompt.py`：验证正常生成、空输入失败、schema 和 guardrails。

## 运行

```bash
python main.py
```

## 测试

```bash
python -m unittest discover -s tests
```

## 实际业务场景

适合模拟“客服工单摘要”：把用户投诉文本整理成标题、摘要、关键点和风险字段，方便主管快速筛选需要升级处理的工单。
