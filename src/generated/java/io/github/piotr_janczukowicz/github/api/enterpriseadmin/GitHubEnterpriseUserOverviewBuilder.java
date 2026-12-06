package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseUserOverviewBuilder {

    private int totalUsers;
    private int adminUsers;
    private int suspendedUsers;

    private GitHubEnterpriseUserOverviewBuilder() {}

    public static GitHubEnterpriseUserOverviewBuilder builder() {
        return new GitHubEnterpriseUserOverviewBuilder();
    }

    public static GitHubEnterpriseUserOverviewBuilder builder(final GitHubEnterpriseUserOverview from) {
        return new GitHubEnterpriseUserOverviewBuilder()
                .totalUsers(from.totalUsers())
                .adminUsers(from.adminUsers())
                .suspendedUsers(from.suspendedUsers());
    }

    public GitHubEnterpriseUserOverviewBuilder totalUsers(final int totalUsers) {
        this.totalUsers = totalUsers;
        return this;
    }

    public GitHubEnterpriseUserOverviewBuilder adminUsers(final int adminUsers) {
        this.adminUsers = adminUsers;
        return this;
    }

    public GitHubEnterpriseUserOverviewBuilder suspendedUsers(final int suspendedUsers) {
        this.suspendedUsers = suspendedUsers;
        return this;
    }

    public GitHubEnterpriseUserOverview build() {
        return new GitHubEnterpriseUserOverview(totalUsers, adminUsers, suspendedUsers);
    }
}
