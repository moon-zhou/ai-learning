# 01 Prompt Engineering

## 目标

学习如何构建稳定、可复用的提示词模板：角色、约束、输出格式、few-shot。

## 最小 Demo

做一个「结构化摘要器」：输入长文本，输出固定 JSON（标题、摘要、要点、风险）。

## OpenSpec 产物

- `openspec/proposal.md`：问题与价值
- `openspec/design.md`：提示词结构与输出 schema
- `openspec/tasks.md`：实现与验收任务

## 验收标准

- 输出始终符合 JSON 结构
- 在 10 组样例上稳定通过

