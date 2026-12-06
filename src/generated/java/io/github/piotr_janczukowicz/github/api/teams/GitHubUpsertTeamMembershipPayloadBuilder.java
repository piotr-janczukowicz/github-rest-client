package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpsertTeamMembershipPayloadBuilder {

    private GitHubTeamRole role;

    private GitHubUpsertTeamMembershipPayloadBuilder() {}

    public static GitHubUpsertTeamMembershipPayloadBuilder builder() {
        return new GitHubUpsertTeamMembershipPayloadBuilder();
    }

    public static GitHubUpsertTeamMembershipPayloadBuilder builder(final GitHubUpsertTeamMembershipPayload from) {
        return new GitHubUpsertTeamMembershipPayloadBuilder()
                .role(from.role());
    }

    public GitHubUpsertTeamMembershipPayloadBuilder role(final GitHubTeamRole role) {
        this.role = role;
        return this;
    }

    public GitHubUpsertTeamMembershipPayload build() {
        return new GitHubUpsertTeamMembershipPayload(role);
    }
}
