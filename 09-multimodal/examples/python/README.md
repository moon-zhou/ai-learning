# Python 示例：票据 OCR 分层解析

## 实际业务场景

适合模拟“报销票据录入”：先用 OCR 文本模拟图片识别结果，再解析商户、日期、金额和币种，缺少关键字段时进入人工复核。

本示例使用标准库实现：

- `domain` 定义票据、解析结果和 Parser Protocol。
- `infrastructure` 提供 `KeyValueReceiptParser`，模拟 OCR 文本解析。
- `application` 提供 `ReceiptService`，校验必填字段、规范金额/币种并计算置信度。
- `tests` 覆盖成功票据和缺失金额拒绝。

运行：

```bash
python3 -m unittest discover -s tests
python3 main.py
```
