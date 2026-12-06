package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubSecretScanningCustomPatternBackfillScanBuilder {

    private String type;
    private String status;
    private Instant completedAt;
    private Instant startedAt;
    private String patternName;
    private String patternScope;

    private GitHubSecretScanningCustomPatternBackfillScanBuilder() {}

    public static GitHubSecretScanningCustomPatternBackfillScanBuilder builder() {
        return new GitHubSecretScanningCustomPatternBackfillScanBuilder();
    }

    public static GitHubSecretScanningCustomPatternBackfillScanBuilder builder(final GitHubSecretScanningCustomPatternBackfillScan from) {
        return new GitHubSecretScanningCustomPatternBackfillScanBuilder()
                .type(from.type())
                .status(from.status())
                .completedAt(from.completedAt())
                .startedAt(from.startedAt())
                .patternName(from.patternName())
                .patternScope(from.patternScope());
    }

    public GitHubSecretScanningCustomPatternBackfillScanBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubSecretScanningCustomPatternBackfillScanBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubSecretScanningCustomPatternBackfillScanBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubSecretScanningCustomPatternBackfillScanBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubSecretScanningCustomPatternBackfillScanBuilder patternName(final String patternName) {
        this.patternName = patternName;
        return this;
    }

    public GitHubSecretScanningCustomPatternBackfillScanBuilder patternScope(final String patternScope) {
        this.patternScope = patternScope;
        return this;
    }

    public GitHubSecretScanningCustomPatternBackfillScan build() {
        return new GitHubSecretScanningCustomPatternBackfillScan(type, status, completedAt, startedAt, patternName, patternScope);
    }
}
