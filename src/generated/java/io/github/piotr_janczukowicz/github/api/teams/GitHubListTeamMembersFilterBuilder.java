package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTeamMembersFilterBuilder {

    private GitHubTeamMembersListRole role;

    private GitHubListTeamMembersFilterBuilder() {}

    public static GitHubListTeamMembersFilterBuilder builder() {
        return new GitHubListTeamMembersFilterBuilder();
    }

    public static GitHubListTeamMembersFilterBuilder builder(final GitHubListTeamMembersFilter from) {
        return new GitHubListTeamMembersFilterBuilder()
                .role(from.role());
    }

    public GitHubListTeamMembersFilterBuilder role(final GitHubTeamMembersListRole role) {
        this.role = role;
        return this;
    }

    public GitHubListTeamMembersFilter build() {
        return new GitHubListTeamMembersFilter(role);
    }
}
