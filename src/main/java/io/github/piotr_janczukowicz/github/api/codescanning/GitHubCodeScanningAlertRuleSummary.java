package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCodeScanningAlertRuleSummary(
        @Nullable String id,
        @Nullable String name,
        @Nullable GitHubCodeScanningAlertRuleSummarySeverity severity,
        @Nullable GitHubCodeScanningAlertRuleSummarySecuritySeverityLevel securitySeverityLevel,
        @Nullable String description,
        @Nullable String fullDescription,
        @Nullable List<String> tags,
        @Nullable String help,
        @Nullable String helpUri) {}
