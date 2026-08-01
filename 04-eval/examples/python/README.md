# Python 示例：分层批量评测

## 实际业务场景

适合模拟“Prompt 改版回归测试”：每次修改 RAG Prompt 或替换模型前，用固定样本集跑批量评测，观察通过率和失败明细是否退化。

本示例把 Eval 从单函数脚本升级为分层项目：

- `app/domain/evaluation.py`：样本、报告、明细、answerer 和 matcher 抽象。
- `app/application/evaluation_runner.py`：批量运行评测并聚合 `total`、`passed`、`failures`、`pass_rate`、`details`。
- `app/infrastructure/deterministic_answerer.py`：标准库实现的确定性待测目标。
- `tests/`：`unittest` 覆盖成功聚合、失败原因和空白输入。
- `main.py`：演示三条样本的评测报告输出。

运行：

```bash
python3 -m unittest discover -s 04-eval/examples/python/tests -t 04-eval/examples/python
python3 04-eval/examples/python/main.py
```
