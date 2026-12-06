package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateAuthenticatedOrganizationMembershipPayloadBuilder {

    private GitHubOrganizationAuthenticatedMembershipState state;

    private GitHubUpdateAuthenticatedOrganizationMembershipPayloadBuilder() {}

    public static GitHubUpdateAuthenticatedOrganizationMembershipPayloadBuilder builder() {
        return new GitHubUpdateAuthenticatedOrganizationMembershipPayloadBuilder();
    }

    public static GitHubUpdateAuthenticatedOrganizationMembershipPayloadBuilder builder(final GitHubUpdateAuthenticatedOrganizationMembershipPayload from) {
        return new GitHubUpdateAuthenticatedOrganizationMembershipPayloadBuilder()
                .state(from.state());
    }

    public GitHubUpdateAuthenticatedOrganizationMembershipPayloadBuilder state(final GitHubOrganizationAuthenticatedMembershipState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateAuthenticatedOrganizationMembershipPayload build() {
        return new GitHubUpdateAuthenticatedOrganizationMembershipPayload(state);
    }
}
