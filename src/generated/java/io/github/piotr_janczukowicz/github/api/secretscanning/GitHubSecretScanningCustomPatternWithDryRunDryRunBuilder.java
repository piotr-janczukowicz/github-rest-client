package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder {

    private Long dryRunId;
    private GitHubSecretScanningCustomPatternWithDryRunDryRunStatus status;
    private int matchCount;
    private Instant startedAt;
    private Instant finishedAt;

    private GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder() {}

    public static GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder builder() {
        return new GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder();
    }

    public static GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder builder(final GitHubSecretScanningCustomPatternWithDryRunDryRun from) {
        return new GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder()
                .dryRunId(from.dryRunId())
                .status(from.status())
                .matchCount(from.matchCount())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt());
    }

    public GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder dryRunId(final Long dryRunId) {
        this.dryRunId = dryRunId;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder status(final GitHubSecretScanningCustomPatternWithDryRunDryRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder matchCount(final int matchCount) {
        this.matchCount = matchCount;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitHubSecretScanningCustomPatternWithDryRunDryRun build() {
        return new GitHubSecretScanningCustomPatternWithDryRunDryRun(dryRunId, status, matchCount, startedAt, finishedAt);
    }
}
