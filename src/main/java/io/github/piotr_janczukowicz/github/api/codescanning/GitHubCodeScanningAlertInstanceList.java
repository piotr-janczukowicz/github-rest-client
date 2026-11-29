package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeScanningAlertInstanceList(
        @Nullable String ref,
        @Nullable String analysisKey,
        @Nullable String environment,
        @Nullable String category,
        @Nullable GitHubCodeScanningAlertInstanceState state,
        @Nullable String commitSha,
        @Nullable GitHubCodeScanningAlertInstanceListMessage message,
        @Nullable GitHubCodeScanningAlertLocation location,
        @Nullable String htmlUrl,
        @Nullable List<@Nullable GitHubCodeScanningAlertClassification> classifications) {}
