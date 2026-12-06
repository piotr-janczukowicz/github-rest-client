package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetLicenseSyncStatusServerInstanceBuilder {

    private String serverId;
    private String hostname;
    private GitHubGetLicenseSyncStatusLastSync lastSync;

    private GitHubGetLicenseSyncStatusServerInstanceBuilder() {}

    public static GitHubGetLicenseSyncStatusServerInstanceBuilder builder() {
        return new GitHubGetLicenseSyncStatusServerInstanceBuilder();
    }

    public static GitHubGetLicenseSyncStatusServerInstanceBuilder builder(final GitHubGetLicenseSyncStatusServerInstance from) {
        return new GitHubGetLicenseSyncStatusServerInstanceBuilder()
                .serverId(from.serverId())
                .hostname(from.hostname())
                .lastSync(from.lastSync());
    }

    public GitHubGetLicenseSyncStatusServerInstanceBuilder serverId(final String serverId) {
        this.serverId = serverId;
        return this;
    }

    public GitHubGetLicenseSyncStatusServerInstanceBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubGetLicenseSyncStatusServerInstanceBuilder lastSync(final GitHubGetLicenseSyncStatusLastSync lastSync) {
        this.lastSync = lastSync;
        return this;
    }

    public GitHubGetLicenseSyncStatusServerInstance build() {
        return new GitHubGetLicenseSyncStatusServerInstance(serverId, hostname, lastSync);
    }
}
