# 05 Observability

## 目标

建立 AI 应用的可观测能力：调用链路、token 消耗、错误分布、慢请求分析。

## 最小 Demo

做一个「调用看板数据生成器」：输出每次调用的 trace、耗时、token 和结果状态。

## OpenSpec 产物

- `openspec/proposal.md`：观测目标与运维价值
- `openspec/design.md`：埋点模型与日志字段
- `openspec/tasks.md`：埋点接入与报表输出

## 验收标准

- 可定位失败原因和慢路径
- 可统计单位请求成本

