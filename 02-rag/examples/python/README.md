# Python 示例：本地关键词 RAG

## 目标

用分层方式实现一个最小 RAG 闭环：问题输入、文档检索、答案生成、引用返回。

## 分层设计

- `domain/document.py`：文档模型和仓库接口。
- `domain/rag_answer.py`：问答结果模型。
- `application/rag_service.py`：检索、评分、回答编排。
- `infrastructure/memory_document_repository.py`：内存知识库实现，按命中词数量排序。
- `main.py`：CLI 演示入口。
- `tests/test_rag_service.py`：验证命中引用、未命中不编造、优先选择高分文档。

## 运行

```bash
python main.py
```

## 测试

```bash
python -m unittest discover -s tests
```

## 实际业务场景

适合模拟“内部制度问答”：员工查询报销、请假、IT 支持规则时，系统必须返回答案来源；没有命中知识时返回“不知道”，避免编造制度。
