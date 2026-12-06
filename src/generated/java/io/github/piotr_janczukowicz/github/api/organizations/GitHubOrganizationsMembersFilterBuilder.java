package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationsMembersFilterBuilder {

    private GitHubOrganizationMembersKind filter;
    private GitHubOrganizationMembersListRole role;

    private GitHubOrganizationsMembersFilterBuilder() {}

    public static GitHubOrganizationsMembersFilterBuilder builder() {
        return new GitHubOrganizationsMembersFilterBuilder();
    }

    public static GitHubOrganizationsMembersFilterBuilder builder(final GitHubOrganizationsMembersFilter from) {
        return new GitHubOrganizationsMembersFilterBuilder()
                .filter(from.filter())
                .role(from.role());
    }

    public GitHubOrganizationsMembersFilterBuilder filter(final GitHubOrganizationMembersKind filter) {
        this.filter = filter;
        return this;
    }

    public GitHubOrganizationsMembersFilterBuilder role(final GitHubOrganizationMembersListRole role) {
        this.role = role;
        return this;
    }

    public GitHubOrganizationsMembersFilter build() {
        return new GitHubOrganizationsMembersFilter(filter, role);
    }
}
