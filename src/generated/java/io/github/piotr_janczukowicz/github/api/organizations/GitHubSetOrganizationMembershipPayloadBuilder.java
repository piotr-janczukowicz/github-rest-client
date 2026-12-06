package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetOrganizationMembershipPayloadBuilder {

    private GitHubOrganizationMembershipRole role;

    private GitHubSetOrganizationMembershipPayloadBuilder() {}

    public static GitHubSetOrganizationMembershipPayloadBuilder builder() {
        return new GitHubSetOrganizationMembershipPayloadBuilder();
    }

    public static GitHubSetOrganizationMembershipPayloadBuilder builder(final GitHubSetOrganizationMembershipPayload from) {
        return new GitHubSetOrganizationMembershipPayloadBuilder()
                .role(from.role());
    }

    public GitHubSetOrganizationMembershipPayloadBuilder role(final GitHubOrganizationMembershipRole role) {
        this.role = role;
        return this;
    }

    public GitHubSetOrganizationMembershipPayload build() {
        return new GitHubSetOrganizationMembershipPayload(role);
    }
}
