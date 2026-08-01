package com.example.ailearning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.ailearning.application.DeploymentHealthService;
import com.example.ailearning.domain.ConfigurationException;
import com.example.ailearning.domain.RuntimeConfig;
import com.example.ailearning.infrastructure.StaticDependencyStatusProvider;
import java.net.URI;
import java.time.Duration;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DeploymentHealthServiceTest {
    @Test
    void buildsValidHealthReportWithSafeConfig() {
        RuntimeConfig config = new RuntimeConfig(
                URI.create("https://models.internal"), "test", Duration.ofSeconds(15), "secret-api-key");
        DeploymentHealthService service = new DeploymentHealthService(
                () -> config,
                new StaticDependencyStatusProvider(Map.of("model-api", true, "vector-store", false)));

        var report = service.healthReport();

        assertEquals("degraded", report.status());
        assertEquals("test", report.safeConfig().get("environmentName"));
        assertEquals("https://models.internal", report.safeConfig().get("modelBaseUrl"));
        assertEquals("[REDACTED]", report.safeConfig().get("modelApiKey"));
        assertFalse(report.dependencies().get("vector-store").available());
    }

    @Test
    void rejectsMissingRequiredModelBaseUrl() {
        assertThrows(ConfigurationException.class,
                () -> new RuntimeConfig(null, "test", Duration.ofSeconds(10), null));
    }
}
