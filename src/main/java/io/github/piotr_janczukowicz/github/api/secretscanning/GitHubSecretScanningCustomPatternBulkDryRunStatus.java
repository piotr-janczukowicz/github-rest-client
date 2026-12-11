package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubSecretScanningCustomPatternBulkDryRunStatus(
        long dryRunId,
        GitHubSecretScanningCustomPatternBulkDryRunStatusStatus status,
        int totalRepos,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant startedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant finishedAt,
        List<GitHubSecretScanningCustomPatternDryRunResult> patterns) {
    public GitHubSecretScanningCustomPatternBulkDryRunStatus {
        requireNonNull(status, "status");
        requireNonNull(patterns, "patterns");
    }
}
