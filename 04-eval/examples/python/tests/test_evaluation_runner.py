import unittest

from app.application.evaluation_runner import EvaluationRunner
from app.domain.evaluation import EvaluationSample
from app.infrastructure.deterministic_answerer import DeterministicAnswerer


class EvaluationRunnerTest(unittest.TestCase):
    def test_aggregates_passes_failures_and_reasons(self) -> None:
        runner = EvaluationRunner(DeterministicAnswerer())

        report = runner.run(
            [
                EvaluationSample(id="rag", question="RAG 是什么", expected_answer="引用"),
                EvaluationSample(id="unknown", question="向量数据库是什么", expected_answer="引用"),
            ]
        )

        self.assertEqual(2, report.total)
        self.assertEqual(1, report.passed)
        self.assertEqual(1, len(report.failures))
        self.assertEqual(0.5, report.pass_rate)
        self.assertTrue(report.details[0].passed)
        self.assertFalse(report.details[1].passed)
        self.assertIn("expected text not found", report.details[1].reason)

    def test_rejects_blank_sample_fields(self) -> None:
        runner = EvaluationRunner(DeterministicAnswerer())

        with self.assertRaisesRegex(ValueError, "question must not be blank"):
            runner.run([EvaluationSample(id="bad", question="  ", expected_answer="引用")])


if __name__ == "__main__":
    unittest.main()
