package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubRepositoryInvitationBuilder {

    private long id;
    private GitHubMinimalRepository repository;
    private GitHubSimpleUser invitee;
    private GitHubSimpleUser inviter;
    private GitHubRepositoryInvitationPermission permissions;
    private Instant createdAt;
    private Boolean expired;
    private String url;
    private String htmlUrl;
    private String nodeId;

    private GitHubRepositoryInvitationBuilder() {}

    public static GitHubRepositoryInvitationBuilder builder() {
        return new GitHubRepositoryInvitationBuilder();
    }

    public static GitHubRepositoryInvitationBuilder builder(final GitHubRepositoryInvitation from) {
        return new GitHubRepositoryInvitationBuilder()
                .id(from.id())
                .repository(from.repository())
                .invitee(from.invitee())
                .inviter(from.inviter())
                .permissions(from.permissions())
                .createdAt(from.createdAt())
                .expired(from.expired())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .nodeId(from.nodeId());
    }

    public GitHubRepositoryInvitationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRepositoryInvitationBuilder repository(final GitHubMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubRepositoryInvitationBuilder invitee(final GitHubSimpleUser invitee) {
        this.invitee = invitee;
        return this;
    }

    public GitHubRepositoryInvitationBuilder inviter(final GitHubSimpleUser inviter) {
        this.inviter = inviter;
        return this;
    }

    public GitHubRepositoryInvitationBuilder permissions(final GitHubRepositoryInvitationPermission permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubRepositoryInvitationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubRepositoryInvitationBuilder expired(final Boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitHubRepositoryInvitationBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubRepositoryInvitationBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubRepositoryInvitationBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubRepositoryInvitation build() {
        return new GitHubRepositoryInvitation(id, repository, invitee, inviter, permissions, createdAt, expired, url, htmlUrl, nodeId);
    }
}
