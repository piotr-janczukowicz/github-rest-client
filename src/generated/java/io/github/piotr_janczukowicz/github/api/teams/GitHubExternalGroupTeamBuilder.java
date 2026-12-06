package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubExternalGroupTeamBuilder {

    private long teamId;
    private String teamName;

    private GitHubExternalGroupTeamBuilder() {}

    public static GitHubExternalGroupTeamBuilder builder() {
        return new GitHubExternalGroupTeamBuilder();
    }

    public static GitHubExternalGroupTeamBuilder builder(final GitHubExternalGroupTeam from) {
        return new GitHubExternalGroupTeamBuilder()
                .teamId(from.teamId())
                .teamName(from.teamName());
    }

    public GitHubExternalGroupTeamBuilder teamId(final long teamId) {
        this.teamId = teamId;
        return this;
    }

    public GitHubExternalGroupTeamBuilder teamName(final String teamName) {
        this.teamName = teamName;
        return this;
    }

    public GitHubExternalGroupTeam build() {
        return new GitHubExternalGroupTeam(teamId, teamName);
    }
}
