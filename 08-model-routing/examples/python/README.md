# Python 示例：分层模型路由

## 实际业务场景

适合模拟“客服请求模型分流”：短文本低风险分类走小模型，高风险投诉分析走大模型，同时返回路由理由和 fallback，控制成本。

本示例将单函数路由升级为分层项目：

- `app/domain/model_route.py`：请求、模型目录和路由结果 dataclass。
- `app/application/model_routing_service.py`：计算复杂度、理由、成本层级和 fallback。
- `tests/test_model_router.py`：覆盖 small-model 成功路径、large-model/fallback 路径和空文本边界。
- `main.py`：演示一次低风险分类路由。

运行：

```bash
python3 -m unittest discover -s tests
python3 main.py
```
