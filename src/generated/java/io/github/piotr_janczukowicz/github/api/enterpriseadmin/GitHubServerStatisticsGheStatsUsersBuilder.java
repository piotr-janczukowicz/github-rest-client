package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsUsersBuilder {

    private Integer totalUsers;
    private Integer adminUsers;
    private Integer suspendedUsers;

    private GitHubServerStatisticsGheStatsUsersBuilder() {}

    public static GitHubServerStatisticsGheStatsUsersBuilder builder() {
        return new GitHubServerStatisticsGheStatsUsersBuilder();
    }

    public static GitHubServerStatisticsGheStatsUsersBuilder builder(final GitHubServerStatisticsGheStatsUsers from) {
        return new GitHubServerStatisticsGheStatsUsersBuilder()
                .totalUsers(from.totalUsers())
                .adminUsers(from.adminUsers())
                .suspendedUsers(from.suspendedUsers());
    }

    public GitHubServerStatisticsGheStatsUsersBuilder totalUsers(final Integer totalUsers) {
        this.totalUsers = totalUsers;
        return this;
    }

    public GitHubServerStatisticsGheStatsUsersBuilder adminUsers(final Integer adminUsers) {
        this.adminUsers = adminUsers;
        return this;
    }

    public GitHubServerStatisticsGheStatsUsersBuilder suspendedUsers(final Integer suspendedUsers) {
        this.suspendedUsers = suspendedUsers;
        return this;
    }

    public GitHubServerStatisticsGheStatsUsers build() {
        return new GitHubServerStatisticsGheStatsUsers(totalUsers, adminUsers, suspendedUsers);
    }
}
