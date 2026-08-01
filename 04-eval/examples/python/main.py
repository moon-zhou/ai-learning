import json
from dataclasses import asdict

from app.application.evaluation_runner import EvaluationRunner
from app.domain.evaluation import EvaluationSample
from app.infrastructure.deterministic_answerer import DeterministicAnswerer


if __name__ == "__main__":
    runner = EvaluationRunner(DeterministicAnswerer())
    report = runner.run(
        [
            EvaluationSample(id="rag", question="RAG 是什么", expected_answer="引用"),
            EvaluationSample(id="eval", question="Eval 如何使用", expected_answer="评分规则"),
            EvaluationSample(id="unknown", question="向量数据库是什么", expected_answer="引用"),
        ]
    )
    print(json.dumps(asdict(report), ensure_ascii=False, indent=2))
