package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate(
        long total,
        long totalPending,
        long totalProcessed,
        long totalFailed,
        long totalEligible,
        long totalAcknowledged,
        List<GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdateBreakdown> breakdown) {
    public GitHubLiveMigrationDetailsTargetStateRepositorySummaryLiveUpdate {
        requireNonNull(breakdown, "breakdown");
    }
}
