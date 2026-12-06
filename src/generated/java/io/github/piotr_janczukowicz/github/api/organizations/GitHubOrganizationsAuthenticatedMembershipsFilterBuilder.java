package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationsAuthenticatedMembershipsFilterBuilder {

    private GitHubOrgMembershipState state;

    private GitHubOrganizationsAuthenticatedMembershipsFilterBuilder() {}

    public static GitHubOrganizationsAuthenticatedMembershipsFilterBuilder builder() {
        return new GitHubOrganizationsAuthenticatedMembershipsFilterBuilder();
    }

    public static GitHubOrganizationsAuthenticatedMembershipsFilterBuilder builder(final GitHubOrganizationsAuthenticatedMembershipsFilter from) {
        return new GitHubOrganizationsAuthenticatedMembershipsFilterBuilder()
                .state(from.state());
    }

    public GitHubOrganizationsAuthenticatedMembershipsFilterBuilder state(final GitHubOrgMembershipState state) {
        this.state = state;
        return this;
    }

    public GitHubOrganizationsAuthenticatedMembershipsFilter build() {
        return new GitHubOrganizationsAuthenticatedMembershipsFilter(state);
    }
}
