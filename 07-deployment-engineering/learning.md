# Deployment Engineering 学习文档

## 学什么

部署工程化关注如何让 AI Demo 从“本机能跑”变成“别人也能跑、环境可切换、失败可诊断”。课程示例把配置读取和健康检查拆成领域模型、应用服务和基础设施适配器，便于替换环境变量、配置中心或真实依赖探针。

## 分层设计

- **domain**：定义 `RuntimeConfig`、`DependencyStatus`、`HealthReport` 和配置异常，集中校验模型地址、环境名和超时时间。
- **application**：`DeploymentHealthService` 读取配置、检查依赖状态，并生成 `up` 或 `degraded` 健康报告。
- **infrastructure**：提供环境变量/映射配置加载器和静态依赖状态 Provider。
- **controller / main.py**：只暴露 `/health` 或命令行演示，不泄露 API Key 等秘密。

## 核心内容

- 配置外置：模型 base URL、环境名、超时时间、API Key 从外部输入读取。
- 配置校验：缺失模型地址、非法 URL、超时越界都会明确拒绝。
- 健康检查：依赖状态通过抽象接口注入，报告整体状态和逐项依赖结果。
- 安全输出：健康报告展示 safe config，密钥只显示 `[REDACTED]` 或 `[NOT_SET]`。

## 图例说明

```mermaid
flowchart LR
    Env[环境变量/配置文件] --> Loader[Config Loader]
    Loader --> Validate[配置校验]
    Validate --> Health[Health Service]
    Health --> Dependencies[依赖状态检查]
    Dependencies --> Report[健康报告]
    Report --> SafeConfig[安全配置摘要]
```

## 实际经验 Case

**从本地 Demo 迁到测试环境失败**：开发本地写死 `localhost` 模型地址，测试环境启动后健康检查通过，但真实调用全部失败。部署工程化要把模型地址、超时、环境名、密钥都外置，并在启动或健康检查时明确暴露“配置是否可用、依赖是否可用”。对外输出配置摘要时必须隐藏密钥。

## 落地经验与坑点

- 不要把 API Key 写到代码、README 示例或日志里。
- 健康检查要区分应用存活和依赖可用，避免“服务 up 但模型不可用”。
- 超时配置必须可调，否则模型慢请求会拖垮线程。
- Demo 也要有一键运行的安全默认值，便于别人学习。

## 验收方式

- 有效配置能生成包含依赖状态的健康报告。
- 缺失必填 `MODEL_BASE_URL` / `ai.model.base-url` 会抛出明确配置错误。
- 健康报告不暴露任何 secret 原文。
