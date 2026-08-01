from app.domain.evaluation import TargetAnswerer


class DeterministicAnswerer(TargetAnswerer):
    def answer(self, question: str) -> str:
        normalized = question.strip()
        if not normalized:
            raise ValueError("question must not be blank")
        if "RAG" in normalized:
            return "RAG 通过检索补充上下文，并要求答案包含可追溯引用。"
        if "Eval" in normalized or "评测" in normalized:
            return "Eval 使用样本、评分规则和聚合报告持续衡量 AI 应用质量。"
        return "不知道"
