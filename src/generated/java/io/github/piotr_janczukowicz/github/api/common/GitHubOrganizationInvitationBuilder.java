package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubOrganizationInvitationBuilder {

    private long id;
    private String login;
    private String email;
    private String role;
    private Instant createdAt;
    private Instant failedAt;
    private String failedReason;
    private GitHubSimpleUser inviter;
    private int teamCount;
    private String nodeId;
    private String invitationTeamsUrl;
    private String invitationSource;

    private GitHubOrganizationInvitationBuilder() {}

    public static GitHubOrganizationInvitationBuilder builder() {
        return new GitHubOrganizationInvitationBuilder();
    }

    public static GitHubOrganizationInvitationBuilder builder(final GitHubOrganizationInvitation from) {
        return new GitHubOrganizationInvitationBuilder()
                .id(from.id())
                .login(from.login())
                .email(from.email())
                .role(from.role())
                .createdAt(from.createdAt())
                .failedAt(from.failedAt())
                .failedReason(from.failedReason())
                .inviter(from.inviter())
                .teamCount(from.teamCount())
                .nodeId(from.nodeId())
                .invitationTeamsUrl(from.invitationTeamsUrl())
                .invitationSource(from.invitationSource());
    }

    public GitHubOrganizationInvitationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubOrganizationInvitationBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubOrganizationInvitationBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubOrganizationInvitationBuilder role(final String role) {
        this.role = role;
        return this;
    }

    public GitHubOrganizationInvitationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrganizationInvitationBuilder failedAt(final Instant failedAt) {
        this.failedAt = failedAt;
        return this;
    }

    public GitHubOrganizationInvitationBuilder failedReason(final String failedReason) {
        this.failedReason = failedReason;
        return this;
    }

    public GitHubOrganizationInvitationBuilder inviter(final GitHubSimpleUser inviter) {
        this.inviter = inviter;
        return this;
    }

    public GitHubOrganizationInvitationBuilder teamCount(final int teamCount) {
        this.teamCount = teamCount;
        return this;
    }

    public GitHubOrganizationInvitationBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubOrganizationInvitationBuilder invitationTeamsUrl(final String invitationTeamsUrl) {
        this.invitationTeamsUrl = invitationTeamsUrl;
        return this;
    }

    public GitHubOrganizationInvitationBuilder invitationSource(final String invitationSource) {
        this.invitationSource = invitationSource;
        return this;
    }

    public GitHubOrganizationInvitation build() {
        return new GitHubOrganizationInvitation(id, login, email, role, createdAt, failedAt, failedReason, inviter, teamCount, nodeId, invitationTeamsUrl, invitationSource);
    }
}
