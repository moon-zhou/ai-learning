# Python 示例：Prompt 安全治理网关

这个示例采用 `app/domain`、`app/application`、`app/infrastructure` 分层：领域层定义安全请求、allow/deny 决策、审计事件和脱敏规则；应用层执行业务策略；基础设施层保存审计事件。

## 行为

- 拒绝空 prompt、超过 2000 字符的 prompt。
- 检测危险短语和未授权工具。
- 对 token/API key/邮箱进行脱敏。
- 为每次允许或拒绝生成不含秘密的审计事件。

## 运行

```

## 实际业务场景

适合模拟“Prompt 安全网关”：在调用模型和工具前检测注入指令、工具权限和敏感信息，拒绝危险请求并生成脱敏审计事件。bash
python3 main.py
python3 -m unittest discover -s tests -p 'test_*.py'
```
