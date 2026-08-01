import json

from app.application.summary_service import SummaryPromptService
from app.domain.summary import SummaryRequest


if __name__ == "__main__":
    service = SummaryPromptService()
    prompt = service.build_prompt(SummaryRequest("AI 应用需要可观测、可评测和安全治理。"))
    print(json.dumps({"prompt": prompt}, ensure_ascii=False, indent=2))
