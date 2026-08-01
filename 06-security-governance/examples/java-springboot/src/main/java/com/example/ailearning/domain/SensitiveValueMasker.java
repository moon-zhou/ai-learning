package com.example.ailearning.domain;

import java.util.regex.Pattern;

public final class SensitiveValueMasker {
    private static final Pattern TOKEN_PATTERN = Pattern.compile("\\b(?:sk|api|ghp|gho|pat)-[A-Za-z0-9_-]{6,}\\b", Pattern.CASE_INSENSITIVE);
    private static final Pattern EMAIL_PATTERN = Pattern.compile("\\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\\b");

    private SensitiveValueMasker() {
    }

    public static String mask(String input) {
        String masked = TOKEN_PATTERN.matcher(input).replaceAll("[REDACTED_TOKEN]");
        return EMAIL_PATTERN.matcher(masked).replaceAll("[REDACTED_EMAIL]");
    }
}
