from app.domain.summary import SummaryPromptPackage, SummaryRequest


class SummaryPromptService:
    def build_prompt(self, request: SummaryRequest) -> str:
        package = self.build_package(request)
        return f"{package.system_prompt}\n\n{package.user_prompt}"

    def build_package(self, request: SummaryRequest) -> SummaryPromptPackage:
        text = request.normalized_text()
        system_prompt = """你是结构化摘要助手。请严格按 schema 输出，不要输出 markdown。"""
        user_prompt = f"""请只输出 JSON：
{{
  "title": "不超过20字",
  "summary": "不超过80字",
  "key_points": ["要点1", "要点2"],
  "risks": ["风险1"]
}}

文本：
{text}
"""
        return SummaryPromptPackage(
            name="structured-summary",
            system_prompt=system_prompt,
            user_prompt=user_prompt,
            output_schema={
                "type": "object",
                "required": ["title", "summary", "key_points", "risks"],
                "properties": {
                    "title": {"type": "string", "maxLength": 20},
                    "summary": {"type": "string", "maxLength": 80},
                    "key_points": {"type": "array", "items": {"type": "string"}},
                    "risks": {"type": "array", "items": {"type": "string"}},
                },
            },
            guardrails=[
                "不要编造原文不存在的信息",
                "无法判断时在 risks 中说明不确定性",
                "输出必须是可解析 JSON",
            ],
        )
