package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLiveMigrationDetailsTargetStateRepositorySummary(
        String namespace,
        String repository,
        long total,
        long totalBackfill,
        long totalLiveUpdate,
        long totalProcessed,
        long totalFailed,
        long totalPending,
        long totalEligible,
        long totalAcknowledged,
        boolean initialGitPushComplete,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLiveMigrationDetailsTargetStateRepositorySummaryBackfill backfill,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate liveUpdate) {
    public GitHubLiveMigrationDetailsTargetStateRepositorySummary {
        requireNonNull(namespace, "namespace");
        requireNonNull(repository, "repository");
    }
}
