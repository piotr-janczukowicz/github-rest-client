package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodeScanningVariantAnalysis(
        long id,
        GitHubSimpleRepository controllerRepo,
        GitHubSimpleUser actor,
        GitHubCodeScanningVariantAnalysisLanguage queryLanguage,
        String queryPackUrl,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Instant completedAt,
        GitHubCodeScanningVariantAnalysisOverallStatus status,
        @Nullable Long actionsWorkflowRunId,
        @Nullable GitHubCodeScanningVariantAnalysisFailureReason failureReason,
        @Nullable List<GitHubCodeScanningVariantAnalysisScannedRepository> scannedRepositories,
        @Nullable GitHubCodeScanningVariantAnalysisSkippedRepositories skippedRepositories) {
    public GitHubCodeScanningVariantAnalysis {
        requireNonNull(controllerRepo, "controllerRepo");
        requireNonNull(actor, "actor");
        requireNonNull(queryLanguage, "queryLanguage");
        requireNonNull(queryPackUrl, "queryPackUrl");
        requireNonNull(status, "status");
    }
}
