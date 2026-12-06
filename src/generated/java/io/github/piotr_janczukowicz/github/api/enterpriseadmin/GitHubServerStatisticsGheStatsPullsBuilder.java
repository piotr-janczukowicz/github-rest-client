package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsPullsBuilder {

    private Integer totalPulls;
    private Integer mergedPulls;
    private Integer mergeablePulls;
    private Integer unmergeablePulls;

    private GitHubServerStatisticsGheStatsPullsBuilder() {}

    public static GitHubServerStatisticsGheStatsPullsBuilder builder() {
        return new GitHubServerStatisticsGheStatsPullsBuilder();
    }

    public static GitHubServerStatisticsGheStatsPullsBuilder builder(final GitHubServerStatisticsGheStatsPulls from) {
        return new GitHubServerStatisticsGheStatsPullsBuilder()
                .totalPulls(from.totalPulls())
                .mergedPulls(from.mergedPulls())
                .mergeablePulls(from.mergeablePulls())
                .unmergeablePulls(from.unmergeablePulls());
    }

    public GitHubServerStatisticsGheStatsPullsBuilder totalPulls(final Integer totalPulls) {
        this.totalPulls = totalPulls;
        return this;
    }

    public GitHubServerStatisticsGheStatsPullsBuilder mergedPulls(final Integer mergedPulls) {
        this.mergedPulls = mergedPulls;
        return this;
    }

    public GitHubServerStatisticsGheStatsPullsBuilder mergeablePulls(final Integer mergeablePulls) {
        this.mergeablePulls = mergeablePulls;
        return this;
    }

    public GitHubServerStatisticsGheStatsPullsBuilder unmergeablePulls(final Integer unmergeablePulls) {
        this.unmergeablePulls = unmergeablePulls;
        return this;
    }

    public GitHubServerStatisticsGheStatsPulls build() {
        return new GitHubServerStatisticsGheStatsPulls(totalPulls, mergedPulls, mergeablePulls, unmergeablePulls);
    }
}
