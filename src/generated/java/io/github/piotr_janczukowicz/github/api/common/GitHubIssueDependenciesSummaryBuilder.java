package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueDependenciesSummaryBuilder {

    private int blockedBy;
    private int blocking;
    private int totalBlockedBy;
    private int totalBlocking;

    private GitHubIssueDependenciesSummaryBuilder() {}

    public static GitHubIssueDependenciesSummaryBuilder builder() {
        return new GitHubIssueDependenciesSummaryBuilder();
    }

    public static GitHubIssueDependenciesSummaryBuilder builder(final GitHubIssueDependenciesSummary from) {
        return new GitHubIssueDependenciesSummaryBuilder()
                .blockedBy(from.blockedBy())
                .blocking(from.blocking())
                .totalBlockedBy(from.totalBlockedBy())
                .totalBlocking(from.totalBlocking());
    }

    public GitHubIssueDependenciesSummaryBuilder blockedBy(final int blockedBy) {
        this.blockedBy = blockedBy;
        return this;
    }

    public GitHubIssueDependenciesSummaryBuilder blocking(final int blocking) {
        this.blocking = blocking;
        return this;
    }

    public GitHubIssueDependenciesSummaryBuilder totalBlockedBy(final int totalBlockedBy) {
        this.totalBlockedBy = totalBlockedBy;
        return this;
    }

    public GitHubIssueDependenciesSummaryBuilder totalBlocking(final int totalBlocking) {
        this.totalBlocking = totalBlocking;
        return this;
    }

    public GitHubIssueDependenciesSummary build() {
        return new GitHubIssueDependenciesSummary(blockedBy, blocking, totalBlockedBy, totalBlocking);
    }
}
