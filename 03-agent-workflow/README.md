# 03 Agent Workflow

## 目标

学习 Agent 的计划-执行-反思流程和多工具编排方式。

## 最小 Demo

做一个「任务代理」：接收目标后自动拆解任务、调用工具、汇总结果。

## OpenSpec 产物

- `openspec/proposal.md`：任务类型与成功定义
- `openspec/design.md`：状态机、工具接口、失败重试
- `openspec/tasks.md`：流程实现与回归检查

## 验收标准

- 可见完整执行轨迹
- 工具失败后可按策略重试或降级

