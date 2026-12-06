package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamMembershipBuilder {

    private String url;
    private GitHubTeamRole role;
    private GitHubTeamMembershipState state;

    private GitHubTeamMembershipBuilder() {}

    public static GitHubTeamMembershipBuilder builder() {
        return new GitHubTeamMembershipBuilder();
    }

    public static GitHubTeamMembershipBuilder builder(final GitHubTeamMembership from) {
        return new GitHubTeamMembershipBuilder()
                .url(from.url())
                .role(from.role())
                .state(from.state());
    }

    public GitHubTeamMembershipBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubTeamMembershipBuilder role(final GitHubTeamRole role) {
        this.role = role;
        return this;
    }

    public GitHubTeamMembershipBuilder state(final GitHubTeamMembershipState state) {
        this.state = state;
        return this;
    }

    public GitHubTeamMembership build() {
        return new GitHubTeamMembership(url, role, state);
    }
}
