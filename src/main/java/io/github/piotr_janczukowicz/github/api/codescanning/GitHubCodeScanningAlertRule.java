package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeScanningAlertRule(
        @Nullable String id,
        @Nullable String name,
        @Nullable GitHubCodeScanningAlertRuleSeverity severity,
        @Nullable GitHubCodeScanningAlertRuleSecuritySeverityLevel securitySeverityLevel,
        @Nullable String description,
        @Nullable String fullDescription,
        @Nullable List<String> tags,
        @Nullable String help,
        @Nullable String helpUri) {}
