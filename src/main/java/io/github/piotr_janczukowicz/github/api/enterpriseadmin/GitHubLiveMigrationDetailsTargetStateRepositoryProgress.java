package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLiveMigrationDetailsTargetStateRepositoryProgress(
        String repositoryNwo,
        long backfillResourcesAdded,
        long backfillResourcesProcessed,
        long backfillResourcesFailed,
        long backfillResourcesEligible,
        long backfillResourcesAcknowledged,
        long liveUpdateResourcesAdded,
        long liveUpdateResourcesProcessed,
        long liveUpdateResourcesEligible,
        long liveUpdateResourcesAcknowledged,
        long liveUpdateResourcesFailed,
        boolean allResourcesSent,
        boolean initialGitPushComplete,
        boolean repositoryLocked) {
    public GitHubLiveMigrationDetailsTargetStateRepositoryProgress {
        requireNonNull(repositoryNwo, "repositoryNwo");
    }
}
