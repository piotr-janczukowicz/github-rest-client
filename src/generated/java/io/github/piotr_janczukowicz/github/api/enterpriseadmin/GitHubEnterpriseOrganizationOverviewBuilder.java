package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOrganizationOverviewBuilder {

    private int totalOrgs;
    private int disabledOrgs;
    private int totalTeams;
    private int totalTeamMembers;

    private GitHubEnterpriseOrganizationOverviewBuilder() {}

    public static GitHubEnterpriseOrganizationOverviewBuilder builder() {
        return new GitHubEnterpriseOrganizationOverviewBuilder();
    }

    public static GitHubEnterpriseOrganizationOverviewBuilder builder(final GitHubEnterpriseOrganizationOverview from) {
        return new GitHubEnterpriseOrganizationOverviewBuilder()
                .totalOrgs(from.totalOrgs())
                .disabledOrgs(from.disabledOrgs())
                .totalTeams(from.totalTeams())
                .totalTeamMembers(from.totalTeamMembers());
    }

    public GitHubEnterpriseOrganizationOverviewBuilder totalOrgs(final int totalOrgs) {
        this.totalOrgs = totalOrgs;
        return this;
    }

    public GitHubEnterpriseOrganizationOverviewBuilder disabledOrgs(final int disabledOrgs) {
        this.disabledOrgs = disabledOrgs;
        return this;
    }

    public GitHubEnterpriseOrganizationOverviewBuilder totalTeams(final int totalTeams) {
        this.totalTeams = totalTeams;
        return this;
    }

    public GitHubEnterpriseOrganizationOverviewBuilder totalTeamMembers(final int totalTeamMembers) {
        this.totalTeamMembers = totalTeamMembers;
        return this;
    }

    public GitHubEnterpriseOrganizationOverview build() {
        return new GitHubEnterpriseOrganizationOverview(totalOrgs, disabledOrgs, totalTeams, totalTeamMembers);
    }
}
