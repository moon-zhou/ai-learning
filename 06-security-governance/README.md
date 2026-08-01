# 06 Security Governance

## 目标

覆盖 AI 场景关键安全问题：Prompt Injection、防越权、敏感信息保护。

## 最小 Demo

做一个「安全网关层」：对输入和工具调用做校验、过滤、审计记录。

## OpenSpec 产物

- `openspec/proposal.md`：威胁模型与保护边界
- `openspec/design.md`：策略规则、拦截链路、审计字段
- `openspec/tasks.md`：规则实现与攻击样例验证

## 验收标准

- 典型注入样例可被拦截
- 敏感信息输出可脱敏

