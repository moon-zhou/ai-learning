# 08 Model Routing

## 目标

学习根据任务复杂度动态选择模型，实现效果与成本平衡。

## 最小 Demo

做一个「模型路由器」：简单任务走小模型，复杂任务走大模型，并记录策略命中率。

## OpenSpec 产物

- `openspec/proposal.md`：路由目标与成本约束
- `openspec/design.md`：路由规则、回退机制、评估方法
- `openspec/tasks.md`：策略实现与对比实验

## 验收标准

- 在可接受质量下降范围内降低平均成本
- 路由决策可解释、可追踪

