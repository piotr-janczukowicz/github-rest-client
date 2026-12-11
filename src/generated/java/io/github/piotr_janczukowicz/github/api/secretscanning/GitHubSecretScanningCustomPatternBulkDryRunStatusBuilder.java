package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder {

    private long dryRunId;
    private GitHubSecretScanningCustomPatternBulkDryRunStatusStatus status;
    private int totalRepos;
    private Instant startedAt;
    private Instant finishedAt;
    private List<GitHubSecretScanningCustomPatternDryRunResult> patterns;

    private GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder() {}

    public static GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder builder() {
        return new GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder();
    }

    public static GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder builder(final GitHubSecretScanningCustomPatternBulkDryRunStatus from) {
        return new GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder()
                .dryRunId(from.dryRunId())
                .status(from.status())
                .totalRepos(from.totalRepos())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt())
                .patterns(from.patterns());
    }

    public GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder dryRunId(final long dryRunId) {
        this.dryRunId = dryRunId;
        return this;
    }

    public GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder status(final GitHubSecretScanningCustomPatternBulkDryRunStatusStatus status) {
        this.status = status;
        return this;
    }

    public GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder totalRepos(final int totalRepos) {
        this.totalRepos = totalRepos;
        return this;
    }

    public GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder patterns(final List<GitHubSecretScanningCustomPatternDryRunResult> patterns) {
        this.patterns = patterns;
        return this;
    }

    public GitHubSecretScanningCustomPatternBulkDryRunStatus build() {
        return new GitHubSecretScanningCustomPatternBulkDryRunStatus(dryRunId, status, totalRepos, startedAt, finishedAt, patterns);
    }
}
