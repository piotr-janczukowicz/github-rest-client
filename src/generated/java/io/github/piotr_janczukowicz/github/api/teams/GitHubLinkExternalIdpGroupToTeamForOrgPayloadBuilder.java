package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLinkExternalIdpGroupToTeamForOrgPayloadBuilder {

    private long groupId;

    private GitHubLinkExternalIdpGroupToTeamForOrgPayloadBuilder() {}

    public static GitHubLinkExternalIdpGroupToTeamForOrgPayloadBuilder builder() {
        return new GitHubLinkExternalIdpGroupToTeamForOrgPayloadBuilder();
    }

    public static GitHubLinkExternalIdpGroupToTeamForOrgPayloadBuilder builder(final GitHubLinkExternalIdpGroupToTeamForOrgPayload from) {
        return new GitHubLinkExternalIdpGroupToTeamForOrgPayloadBuilder()
                .groupId(from.groupId());
    }

    public GitHubLinkExternalIdpGroupToTeamForOrgPayloadBuilder groupId(final long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitHubLinkExternalIdpGroupToTeamForOrgPayload build() {
        return new GitHubLinkExternalIdpGroupToTeamForOrgPayload(groupId);
    }
}
