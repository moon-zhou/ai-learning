from app.application.support_answer_service import SupportAnswerService
from app.infrastructure.memory_faq_repository import MemoryFaqRepository


if __name__ == "__main__":
    service = SupportAnswerService(MemoryFaqRepository.default())
    print(service.answer("如何申请退款？"))
