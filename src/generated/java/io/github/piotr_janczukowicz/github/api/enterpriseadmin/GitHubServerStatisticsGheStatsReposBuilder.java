package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsReposBuilder {

    private Integer totalRepos;
    private Integer rootRepos;
    private Integer forkRepos;
    private Integer orgRepos;
    private Integer totalPushes;
    private Integer totalWikis;

    private GitHubServerStatisticsGheStatsReposBuilder() {}

    public static GitHubServerStatisticsGheStatsReposBuilder builder() {
        return new GitHubServerStatisticsGheStatsReposBuilder();
    }

    public static GitHubServerStatisticsGheStatsReposBuilder builder(final GitHubServerStatisticsGheStatsRepos from) {
        return new GitHubServerStatisticsGheStatsReposBuilder()
                .totalRepos(from.totalRepos())
                .rootRepos(from.rootRepos())
                .forkRepos(from.forkRepos())
                .orgRepos(from.orgRepos())
                .totalPushes(from.totalPushes())
                .totalWikis(from.totalWikis());
    }

    public GitHubServerStatisticsGheStatsReposBuilder totalRepos(final Integer totalRepos) {
        this.totalRepos = totalRepos;
        return this;
    }

    public GitHubServerStatisticsGheStatsReposBuilder rootRepos(final Integer rootRepos) {
        this.rootRepos = rootRepos;
        return this;
    }

    public GitHubServerStatisticsGheStatsReposBuilder forkRepos(final Integer forkRepos) {
        this.forkRepos = forkRepos;
        return this;
    }

    public GitHubServerStatisticsGheStatsReposBuilder orgRepos(final Integer orgRepos) {
        this.orgRepos = orgRepos;
        return this;
    }

    public GitHubServerStatisticsGheStatsReposBuilder totalPushes(final Integer totalPushes) {
        this.totalPushes = totalPushes;
        return this;
    }

    public GitHubServerStatisticsGheStatsReposBuilder totalWikis(final Integer totalWikis) {
        this.totalWikis = totalWikis;
        return this;
    }

    public GitHubServerStatisticsGheStatsRepos build() {
        return new GitHubServerStatisticsGheStatsRepos(totalRepos, rootRepos, forkRepos, orgRepos, totalPushes, totalWikis);
    }
}
