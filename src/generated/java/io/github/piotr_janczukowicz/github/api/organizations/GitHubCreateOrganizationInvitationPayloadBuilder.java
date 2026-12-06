package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateOrganizationInvitationPayloadBuilder {

    private Long inviteeId;
    private String email;
    private GitHubOrganizationInvitationRole role;
    private List<Long> teamIds;

    private GitHubCreateOrganizationInvitationPayloadBuilder() {}

    public static GitHubCreateOrganizationInvitationPayloadBuilder builder() {
        return new GitHubCreateOrganizationInvitationPayloadBuilder();
    }

    public static GitHubCreateOrganizationInvitationPayloadBuilder builder(final GitHubCreateOrganizationInvitationPayload from) {
        return new GitHubCreateOrganizationInvitationPayloadBuilder()
                .inviteeId(from.inviteeId())
                .email(from.email())
                .role(from.role())
                .teamIds(from.teamIds());
    }

    public GitHubCreateOrganizationInvitationPayloadBuilder inviteeId(final Long inviteeId) {
        this.inviteeId = inviteeId;
        return this;
    }

    public GitHubCreateOrganizationInvitationPayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubCreateOrganizationInvitationPayloadBuilder role(final GitHubOrganizationInvitationRole role) {
        this.role = role;
        return this;
    }

    public GitHubCreateOrganizationInvitationPayloadBuilder teamIds(final List<Long> teamIds) {
        this.teamIds = teamIds;
        return this;
    }

    public GitHubCreateOrganizationInvitationPayload build() {
        return new GitHubCreateOrganizationInvitationPayload(inviteeId, email, role, teamIds);
    }
}
