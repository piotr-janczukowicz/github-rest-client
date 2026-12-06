package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubServerStatisticsBuilder {

    private String serverId;
    private Instant collectionDate;
    private String schemaVersion;
    private String ghesVersion;
    private String hostName;
    private GitHubServerStatisticsGithubConnect githubConnect;
    private GitHubServerStatisticsGheStats gheStats;
    private GitHubServerStatisticsDormantUsers dormantUsers;
    private GitHubServerStatisticsActions actionsStats;
    private GitHubServerStatisticsPackages packagesStats;

    private GitHubServerStatisticsBuilder() {}

    public static GitHubServerStatisticsBuilder builder() {
        return new GitHubServerStatisticsBuilder();
    }

    public static GitHubServerStatisticsBuilder builder(final GitHubServerStatistics from) {
        return new GitHubServerStatisticsBuilder()
                .serverId(from.serverId())
                .collectionDate(from.collectionDate())
                .schemaVersion(from.schemaVersion())
                .ghesVersion(from.ghesVersion())
                .hostName(from.hostName())
                .githubConnect(from.githubConnect())
                .gheStats(from.gheStats())
                .dormantUsers(from.dormantUsers())
                .actionsStats(from.actionsStats())
                .packagesStats(from.packagesStats());
    }

    public GitHubServerStatisticsBuilder serverId(final String serverId) {
        this.serverId = serverId;
        return this;
    }

    public GitHubServerStatisticsBuilder collectionDate(final Instant collectionDate) {
        this.collectionDate = collectionDate;
        return this;
    }

    public GitHubServerStatisticsBuilder schemaVersion(final String schemaVersion) {
        this.schemaVersion = schemaVersion;
        return this;
    }

    public GitHubServerStatisticsBuilder ghesVersion(final String ghesVersion) {
        this.ghesVersion = ghesVersion;
        return this;
    }

    public GitHubServerStatisticsBuilder hostName(final String hostName) {
        this.hostName = hostName;
        return this;
    }

    public GitHubServerStatisticsBuilder githubConnect(final GitHubServerStatisticsGithubConnect githubConnect) {
        this.githubConnect = githubConnect;
        return this;
    }

    public GitHubServerStatisticsBuilder gheStats(final GitHubServerStatisticsGheStats gheStats) {
        this.gheStats = gheStats;
        return this;
    }

    public GitHubServerStatisticsBuilder dormantUsers(final GitHubServerStatisticsDormantUsers dormantUsers) {
        this.dormantUsers = dormantUsers;
        return this;
    }

    public GitHubServerStatisticsBuilder actionsStats(final GitHubServerStatisticsActions actionsStats) {
        this.actionsStats = actionsStats;
        return this;
    }

    public GitHubServerStatisticsBuilder packagesStats(final GitHubServerStatisticsPackages packagesStats) {
        this.packagesStats = packagesStats;
        return this;
    }

    public GitHubServerStatistics build() {
        return new GitHubServerStatistics(serverId, collectionDate, schemaVersion, ghesVersion, hostName, githubConnect, gheStats, dormantUsers, actionsStats, packagesStats);
    }
}
