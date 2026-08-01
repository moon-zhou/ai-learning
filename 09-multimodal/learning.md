# Multimodal 学习文档

## 学什么

多模态工程常从 OCR 文本结构化开始。课程级示例需要区分 OCR 解析适配器、应用校验服务和领域结果，避免把字段解析、校验、HTTP 响应写在一个函数里。

## 分层设计

- `domain`：`Receipt`、`ReceiptParseResult`、`ReceiptParser` 抽象。
- `infrastructure`：`KeyValueReceiptParser` 模拟 OCR 后的 key-value 解析器。
- `application`：`ReceiptService` 规范字段、校验必填项、计算置信度。

## 行为

输入 OCR 文本后输出商户、日期、金额、币种、有效标记和置信度。缺失 `merchant/date/amount` 任一字段时拒绝返回半成品。

## 图例说明

```mermaid
flowchart LR
    Image[票据图片] --> OCR[OCR/视觉模型]
    OCR --> Text[OCR 文本]
    Text --> Parser[字段解析器]
    Parser --> Validate{字段完整?}
    Validate -->|是| Receipt[结构化票据]
    Validate -->|否| Error[缺失字段错误]
    Receipt --> Confidence[置信度/校验结果]
```

## 实际经验 Case

**报销票据自动录入**：用户上传餐饮发票截图，系统要识别商户、日期、金额。真实项目里 OCR 会出现错字、漏字段、金额格式不一致。课程示例先用文本模拟 OCR，重点学习字段标准化和缺失字段处理；等流程稳定后再替换为真实视觉模型。

## 落地经验与坑点

- 多模态输入失败率高，必须保留原图、OCR 文本和结构化结果的关联。
- 金额、日期要规范化，不能直接相信模型输出的字符串。
- 缺少关键字段时应进入人工复核，不要自动通过。
- 先用 OCR 文本模拟能降低学习复杂度，再逐步接入图片模型。

## 验收方式

- 完整票据可解析并规范化金额和币种。
- 缺少金额等必填字段时明确报错。
