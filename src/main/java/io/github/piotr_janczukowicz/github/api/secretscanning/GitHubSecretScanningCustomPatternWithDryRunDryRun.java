package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubSecretScanningCustomPatternWithDryRunDryRun(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long dryRunId,
        GitHubSecretScanningCustomPatternWithDryRunDryRunStatus status,
        int matchCount,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant startedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant finishedAt) {
    public GitHubSecretScanningCustomPatternWithDryRunDryRun {
        requireNonNull(status, "status");
    }
}
