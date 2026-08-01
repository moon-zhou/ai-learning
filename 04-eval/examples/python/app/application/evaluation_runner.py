from app.domain.evaluation import (
    AnswerMatcher,
    ContainsTextMatcher,
    EvaluationDetail,
    EvaluationReport,
    EvaluationSample,
    TargetAnswerer,
)


class EvaluationRunner:
    def __init__(self, answerer: TargetAnswerer, matcher: AnswerMatcher | None = None) -> None:
        self._answerer = answerer
        self._matcher = matcher or ContainsTextMatcher()

    def run(self, samples: list[EvaluationSample]) -> EvaluationReport:
        if not samples:
            raise ValueError("samples must not be empty")

        details: list[EvaluationDetail] = []
        for sample in samples:
            actual_answer = self._answerer.answer(sample.question.strip())
            match = self._matcher.match(sample.expected_answer, actual_answer)
            details.append(
                EvaluationDetail(
                    sample_id=sample.id,
                    question=sample.question.strip(),
                    expected_answer=sample.expected_answer.strip(),
                    actual_answer=actual_answer,
                    passed=match.passed,
                    reason=match.reason,
                )
            )

        failures = [detail for detail in details if not detail.passed]
        passed = len(details) - len(failures)
        return EvaluationReport(
            total=len(details),
            passed=passed,
            failures=failures,
            pass_rate=passed / len(details),
            details=details,
        )
