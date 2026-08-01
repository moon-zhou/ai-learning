# Python 示例：Observed AI Step Runner

## 实际业务场景

适合模拟“AI 慢请求排查”：包装检索、重排、生成等步骤，记录 trace id、耗时、状态和安全元数据，定位到底是哪一步拖慢。

本示例把调用观测从装饰器片段升级为标准库分层项目：

- `app/domain/observation.py`：观测记录、状态枚举、recorder 与 clock 协议。
- `app/application/observed_step_runner.py`：包装 AI 步骤，记录成功/失败、延迟和安全元数据。
- `app/infrastructure/`：内存 recorder 与序列 clock，便于演示和测试。
- `tests/`：`unittest` 覆盖成功观测、失败观测、异常重抛和敏感字段过滤。
- `main.py`：演示一次 generate 步骤的观测结果。

运行：

```bash
python3 -m unittest discover -s 05-observability/examples/python/tests -t 05-observability/examples/python
python3 05-observability/examples/python/main.py
```
