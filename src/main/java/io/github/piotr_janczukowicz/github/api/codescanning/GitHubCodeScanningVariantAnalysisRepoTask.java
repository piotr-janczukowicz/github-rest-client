package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodeScanningVariantAnalysisRepoTask(
        GitHubSimpleRepository repository,
        GitHubCodeScanningVariantAnalysisStatus analysisStatus,
        @Nullable Long artifactSizeInBytes,
        @Nullable Integer resultCount,
        @Nullable String failureMessage,
        @Nullable String databaseCommitSha,
        @Nullable String sourceLocationPrefix,
        @Nullable String artifactUrl) {
    public GitHubCodeScanningVariantAnalysisRepoTask {
        requireNonNull(repository, "repository");
        requireNonNull(analysisStatus, "analysisStatus");
    }
}
