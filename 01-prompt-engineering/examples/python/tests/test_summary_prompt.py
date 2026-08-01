import unittest

from app.application.summary_service import SummaryPromptService
from app.domain.summary import SummaryRequest


class SummaryPromptServiceTest(unittest.TestCase):
    def test_builds_structured_summary_prompt(self) -> None:
        service = SummaryPromptService()

        prompt = service.build_prompt(SummaryRequest(text="AI 应用需要稳定输出结构。"))

        self.assertIn("只输出 JSON", prompt)
        self.assertIn("key_points", prompt)
        self.assertIn("AI 应用需要稳定输出结构。", prompt)

    def test_rejects_blank_text(self) -> None:
        service = SummaryPromptService()

        with self.assertRaises(ValueError):
            service.build_prompt(SummaryRequest(text=" "))

    def test_builds_prompt_package_with_schema_and_guardrails(self) -> None:
        service = SummaryPromptService()

        package = service.build_package(SummaryRequest(text="AI 应用要控制输出格式和风险。"))

        self.assertEqual("structured-summary", package.name)
        self.assertIn("title", package.output_schema["required"])
        self.assertIn("不要编造原文不存在的信息", package.guardrails)
        self.assertIn("AI 应用要控制输出格式和风险。", package.user_prompt)


if __name__ == "__main__":
    unittest.main()
