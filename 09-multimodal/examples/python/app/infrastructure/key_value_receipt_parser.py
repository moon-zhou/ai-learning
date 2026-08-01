class KeyValueReceiptParser:
    def parse_fields(self, ocr_text: str) -> dict[str, str]:
        if ocr_text is None or not ocr_text.strip():
            raise ValueError("ocr_text must not be blank")
        fields: dict[str, str] = {}
        for line in ocr_text.splitlines():
            if ":" not in line:
                continue
            key, value = line.split(":", 1)
            normalized_key = key.strip().lower()
            normalized_value = value.strip()
            if normalized_key and normalized_value:
                fields[normalized_key] = normalized_value
        return fields
