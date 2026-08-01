# Python 示例：配置加载与健康报告

这个示例采用 `app/domain`、`app/application`、`app/infrastructure` 分层：领域层校验运行配置并定义健康报告；应用层组装报告；基础设施层从环境变量或映射读取配置并提供依赖状态。

## 行为

- 读取 `MODEL_BASE_URL`、`ENVIRONMENT_NAME`、`REQUEST_TIMEOUT_SECONDS`、`MODEL_API_KEY`。
- 校验模型地址必须是 http(s) URL，超时时间必须在 1 到 60 秒之间。
- 通过依赖状态抽象生成 `up` 或 `degraded` 报告。
- safe config 不输出密钥原文。

## 运行

```

## 实际业务场景

适合模拟“AI 服务部署自检”：服务启动后读取模型地址、环境名、超时配置并检查依赖状态，同时保证健康报告不泄露 API Key。bash
MODEL_BASE_URL=https://models.internal ENVIRONMENT_NAME=dev REQUEST_TIMEOUT_SECONDS=10 MODEL_API_KEY=secret python3 main.py
python3 -m unittest discover -s tests -p 'test_*.py'
```
