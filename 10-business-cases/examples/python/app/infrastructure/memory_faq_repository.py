from app.domain.support import FaqEntry


class MemoryFaqRepository:
    def __init__(self, entries: list[FaqEntry]) -> None:
        self._entries = entries

    @classmethod
    def default(cls) -> "MemoryFaqRepository":
        return cls([
            FaqEntry("FAQ-REFUND", "退款", "订单支付后 7 天内可申请退款。"),
            FaqEntry("FAQ-INVOICE", "发票", "发票可在订单详情页申请。"),
        ])

    def find_match(self, question: str) -> FaqEntry | None:
        return next((entry for entry in self._entries if entry.keyword in question), None)
