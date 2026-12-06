package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationsPendingInvitationsFilterBuilder {

    private GitHubOrganizationPendingInvitationRole role;
    private GitHubOrganizationPendingInvitationSource invitationSource;

    private GitHubOrganizationsPendingInvitationsFilterBuilder() {}

    public static GitHubOrganizationsPendingInvitationsFilterBuilder builder() {
        return new GitHubOrganizationsPendingInvitationsFilterBuilder();
    }

    public static GitHubOrganizationsPendingInvitationsFilterBuilder builder(final GitHubOrganizationsPendingInvitationsFilter from) {
        return new GitHubOrganizationsPendingInvitationsFilterBuilder()
                .role(from.role())
                .invitationSource(from.invitationSource());
    }

    public GitHubOrganizationsPendingInvitationsFilterBuilder role(final GitHubOrganizationPendingInvitationRole role) {
        this.role = role;
        return this;
    }

    public GitHubOrganizationsPendingInvitationsFilterBuilder invitationSource(final GitHubOrganizationPendingInvitationSource invitationSource) {
        this.invitationSource = invitationSource;
        return this;
    }

    public GitHubOrganizationsPendingInvitationsFilter build() {
        return new GitHubOrganizationsPendingInvitationsFilter(role, invitationSource);
    }
}
