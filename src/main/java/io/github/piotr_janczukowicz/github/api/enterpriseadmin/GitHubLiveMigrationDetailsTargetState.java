package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLiveMigrationDetailsTargetState(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant lastUpdated,
        boolean targetUnavailable,
        List<GitHubLiveMigrationDetailsTargetStateRepositorySummary> repositorySummaries,
        List<GitHubLiveMigrationDetailsTargetStateRepositoryProgress> repositoryProgress,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLiveMigrationDetailsTargetStateTerminalFailure terminalFailure) {
    public GitHubLiveMigrationDetailsTargetState {
        requireNonNull(repositorySummaries, "repositorySummaries");
        requireNonNull(repositoryProgress, "repositoryProgress");
    }
}
