# Java/Spring Boot 示例：本地关键词 RAG

## 目标

提供 `/rag/answer` 接口，完成检索、回答和引用返回的最小 RAG 闭环。

## 分层设计

- `domain/Document.java`：知识文档模型。
- `domain/DocumentRepository.java`：文档仓库接口。
- `domain/DocumentMatch.java`：检索命中结果，包含命中词和分数。
- `domain/RagAnswer.java`：问答结果模型。
- `application/RagService.java`：检索和回答编排。
- `infrastructure/MemoryDocumentRepository.java`：内存知识库实现，按命中词数量排序。
- `controller/RagController.java`：HTTP 入口。
- `src/test/.../RagServiceTest.java`：验证命中引用、未命中不编造、优先选择高分文档。

## 运行

```bash
mvn spring-boot:run
```

## 测试

```bash
mvn test
```

## 实际业务场景

适合模拟“知识库问答服务”：通过 `/rag/answer` 接口返回答案、引用、置信度和命中词，前端可把引用展示给用户复核。
