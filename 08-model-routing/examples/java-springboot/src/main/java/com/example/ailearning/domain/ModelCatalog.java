package com.example.ailearning.domain;

public record ModelCatalog(ModelProfile smallModel, ModelProfile largeModel) {
    public static ModelCatalog defaults() {
        return new ModelCatalog(
                new ModelProfile("small-model", "low", 39),
                new ModelProfile("large-model", "high", 100)
        );
    }
}
