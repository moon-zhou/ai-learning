# Python 示例：最小 Agent Workflow

## 目标

用分层方式实现一个出行建议 Agent：计划步骤、调用天气工具、记录工具轨迹、生成最终建议。

## 分层设计

- `domain/agent.py`：Agent 结果、工具调用轨迹和工具接口。
- `application/travel_agent_service.py`：计划、工具调用、失败重试和结果生成。
- `infrastructure/weather_tool.py`：静态天气工具实现。
- `main.py`：CLI 演示入口。
- `tests/test_agent_service.py`：验证执行轨迹、输入校验和工具失败后重试。

## 运行

```bash
python main.py
```

## 测试

```bash
python -m unittest discover -s tests
```

## 实际业务场景

适合模拟“运营日报代理”：Agent 按计划调用数据工具，记录成功或失败轨迹，工具临时失败时重试一次，便于排查日报生成异常。
