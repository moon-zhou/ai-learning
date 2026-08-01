# AI Learning Cases

这个目录用于沉淀 AI 学习案例，按「从能力到工程落地」的顺序组织，每个 case 都建议用最小可运行 Demo（1-2 天）完成。

## 学习路径

1. `01-prompt-engineering`
2. `02-rag`
3. `03-agent-workflow`
4. `04-eval`
5. `05-observability`
6. `06-security-governance`
7. `07-deployment-engineering`
8. `08-model-routing`
9. `09-multimodal`
10. `10-business-cases`

## 统一交付规范（每个 case 都执行）

- OpenSpec 三件套：`proposal.md`、`design.md`、`tasks.md`
- 最小可运行 Demo（可本地运行）
- 验收记录（功能、延迟、成本或风险点）

## 推荐目录模板（复制到每个 case）

```text
case-name/
  README.md
  learning.md
  openspec/
    proposal.md
    design.md
    tasks.md
  examples/
    python/
      README.md
      main.py
      app/
        domain/
        application/
        infrastructure/
      tests/
    java-springboot/
      README.md
      pom.xml
      src/main/java/com/example/ailearning/
        controller/
        application/
        domain/
        infrastructure/
        Application.java
      src/test/java/com/example/ailearning/
```

## 示例要求

每个阶段都配一个 Python 示例和一个 Java/Spring Boot 示例。示例需要体现课程级分层设计：

- `domain`：核心模型、接口和业务约束。
- `application`：用例编排和业务流程。
- `infrastructure`：内存仓库、模拟工具、外部依赖适配。
- `controller` / `main.py`：输入输出入口，避免承载业务逻辑。
- `tests`：覆盖核心成功路径和失败路径。

示例保持最小可运行，但不能只是单函数片段。

## 学习文档要求

每个阶段的 `learning.md` 不只写理论，还需要包含：

- `图例说明`：用 Mermaid 解释流程、分层或交互。
- `实际经验 Case`：说明真实项目里可能遇到的业务场景。
- `落地经验与坑点`：记录工程落地时常见失败模式、排查方法和取舍。
