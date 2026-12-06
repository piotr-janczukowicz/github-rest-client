package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListTeamsFilterBuilder {

    private GitHubTeamListType teamType;

    private GitHubListTeamsFilterBuilder() {}

    public static GitHubListTeamsFilterBuilder builder() {
        return new GitHubListTeamsFilterBuilder();
    }

    public static GitHubListTeamsFilterBuilder builder(final GitHubListTeamsFilter from) {
        return new GitHubListTeamsFilterBuilder()
                .teamType(from.teamType());
    }

    public GitHubListTeamsFilterBuilder teamType(final GitHubTeamListType teamType) {
        this.teamType = teamType;
        return this;
    }

    public GitHubListTeamsFilter build() {
        return new GitHubListTeamsFilter(teamType);
    }
}
