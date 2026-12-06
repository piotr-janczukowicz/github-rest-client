package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsHooksBuilder {

    private Integer totalHooks;
    private Integer activeHooks;
    private Integer inactiveHooks;

    private GitHubServerStatisticsGheStatsHooksBuilder() {}

    public static GitHubServerStatisticsGheStatsHooksBuilder builder() {
        return new GitHubServerStatisticsGheStatsHooksBuilder();
    }

    public static GitHubServerStatisticsGheStatsHooksBuilder builder(final GitHubServerStatisticsGheStatsHooks from) {
        return new GitHubServerStatisticsGheStatsHooksBuilder()
                .totalHooks(from.totalHooks())
                .activeHooks(from.activeHooks())
                .inactiveHooks(from.inactiveHooks());
    }

    public GitHubServerStatisticsGheStatsHooksBuilder totalHooks(final Integer totalHooks) {
        this.totalHooks = totalHooks;
        return this;
    }

    public GitHubServerStatisticsGheStatsHooksBuilder activeHooks(final Integer activeHooks) {
        this.activeHooks = activeHooks;
        return this;
    }

    public GitHubServerStatisticsGheStatsHooksBuilder inactiveHooks(final Integer inactiveHooks) {
        this.inactiveHooks = inactiveHooks;
        return this;
    }

    public GitHubServerStatisticsGheStatsHooks build() {
        return new GitHubServerStatisticsGheStatsHooks(totalHooks, activeHooks, inactiveHooks);
    }
}
