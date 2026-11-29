package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeScanningDefaultSetup(
        @Nullable GitHubCodeScanningDefaultSetupState state,
        @Nullable List<GitHubCodeScanningDefaultSetupLanguage> languages,
        @Nullable GitHubCodeScanningDefaultSetupRunnerType runnerType,
        @Nullable String runnerLabel,
        @Nullable GitHubCodeScanningDefaultSetupQuerySuite querySuite,
        @Nullable GitHubCodeScanningDefaultSetupThreatModel threatModel,
        @Nullable Instant updatedAt,
        @Nullable GitHubCodeScanningDefaultSetupSchedule schedule) {}
