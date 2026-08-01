# Java/Spring Boot 示例：票据 OCR 分层解析

## 实际业务场景

适合模拟“票据解析后端服务”：前端上传 OCR 文本，后端返回结构化票据、置信度和校验结果，缺字段时返回明确错误。

项目结构：

- `domain`：`Receipt`、`ReceiptParseResult`、`ReceiptParser` 接口。
- `infrastructure`：`KeyValueReceiptParser` 解析 OCR key-value 文本。
- `application`：`ReceiptService` 做字段校验、金额规范化和置信度计算。
- `controller/config`：HTTP 适配和统一错误响应。

测试覆盖完整票据解析和缺失必填字段拒绝。

```bash
mvn test
```
