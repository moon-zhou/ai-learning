package com.example.ailearning.infrastructure;

import com.example.ailearning.domain.FaqEntry;
import com.example.ailearning.domain.FaqRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class MemoryFaqRepository implements FaqRepository {
    private final List<FaqEntry> entries;

    public MemoryFaqRepository() {
        this(defaultEntries());
    }

    public MemoryFaqRepository(List<FaqEntry> entries) {
        this.entries = List.copyOf(entries);
    }

    public static MemoryFaqRepository defaults() {
        return new MemoryFaqRepository(defaultEntries());
    }

    @Override
    public Optional<FaqEntry> findMatch(String question) {
        return entries.stream()
                .filter(entry -> question.contains(entry.keyword()))
                .findFirst();
    }

    private static List<FaqEntry> defaultEntries() {
        return List.of(
                new FaqEntry("FAQ-REFUND", "退款", "订单支付后 7 天内可申请退款。"),
                new FaqEntry("FAQ-INVOICE", "发票", "发票可在订单详情页申请。")
        );
    }
}
