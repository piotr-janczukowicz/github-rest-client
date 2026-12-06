package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitStatsBuilder {

    private Integer additions;
    private Integer deletions;
    private Integer total;

    private GitHubCommitStatsBuilder() {}

    public static GitHubCommitStatsBuilder builder() {
        return new GitHubCommitStatsBuilder();
    }

    public static GitHubCommitStatsBuilder builder(final GitHubCommitStats from) {
        return new GitHubCommitStatsBuilder()
                .additions(from.additions())
                .deletions(from.deletions())
                .total(from.total());
    }

    public GitHubCommitStatsBuilder additions(final Integer additions) {
        this.additions = additions;
        return this;
    }

    public GitHubCommitStatsBuilder deletions(final Integer deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubCommitStatsBuilder total(final Integer total) {
        this.total = total;
        return this;
    }

    public GitHubCommitStats build() {
        return new GitHubCommitStats(additions, deletions, total);
    }
}
