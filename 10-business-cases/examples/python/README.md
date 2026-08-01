# Python 示例：客服问答助手

## 实际业务场景

适合模拟“售后 FAQ 助手”：退款、发票等标准问题自动回答并给出引用；复杂投诉或未命中问题自动转人工，避免错误回复。

分层结构：

- `domain`：`FaqEntry`、`SupportAnswer`、`FaqRepository` Protocol。
- `infrastructure`：`MemoryFaqRepository` 保存示例 FAQ。
- `application`：`SupportAnswerService` 返回命中答案或升级结果。
- `tests`：覆盖 FAQ 命中、无命中升级和空问题守卫。

运行：

```bash
python3 -m unittest discover -s tests
python3 main.py
```
