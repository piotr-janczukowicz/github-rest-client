package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsGistsBuilder {

    private Integer totalGists;
    private Integer privateGists;
    private Integer publicGists;

    private GitHubServerStatisticsGheStatsGistsBuilder() {}

    public static GitHubServerStatisticsGheStatsGistsBuilder builder() {
        return new GitHubServerStatisticsGheStatsGistsBuilder();
    }

    public static GitHubServerStatisticsGheStatsGistsBuilder builder(final GitHubServerStatisticsGheStatsGists from) {
        return new GitHubServerStatisticsGheStatsGistsBuilder()
                .totalGists(from.totalGists())
                .privateGists(from.privateGists())
                .publicGists(from.publicGists());
    }

    public GitHubServerStatisticsGheStatsGistsBuilder totalGists(final Integer totalGists) {
        this.totalGists = totalGists;
        return this;
    }

    public GitHubServerStatisticsGheStatsGistsBuilder privateGists(final Integer privateGists) {
        this.privateGists = privateGists;
        return this;
    }

    public GitHubServerStatisticsGheStatsGistsBuilder publicGists(final Integer publicGists) {
        this.publicGists = publicGists;
        return this;
    }

    public GitHubServerStatisticsGheStatsGists build() {
        return new GitHubServerStatisticsGheStatsGists(totalGists, privateGists, publicGists);
    }
}
