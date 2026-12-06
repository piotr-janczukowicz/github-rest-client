package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;

@Generated
public final class GitHubCopilotSpaceUserCollaboratorBuilder {

    private String name;
    private String email;
    private String login;
    private long id;
    private String nodeId;
    private String avatarUrl;
    private String gravatarId;
    private String url;
    private String htmlUrl;
    private String followersUrl;
    private String followingUrl;
    private String gistsUrl;
    private String starredUrl;
    private String subscriptionsUrl;
    private String organizationsUrl;
    private String reposUrl;
    private String eventsUrl;
    private String receivedEventsUrl;
    private String type;
    private boolean siteAdmin;
    private Instant starredAt;
    private GitHubUserViewType userViewType;
    private GitHubCopilotSpaceUserCollaboratorActorType actorType;
    private GitHubCopilotSpaceCollaboratorRole role;

    private GitHubCopilotSpaceUserCollaboratorBuilder() {}

    public static GitHubCopilotSpaceUserCollaboratorBuilder builder() {
        return new GitHubCopilotSpaceUserCollaboratorBuilder();
    }

    public static GitHubCopilotSpaceUserCollaboratorBuilder builder(final GitHubCopilotSpaceUserCollaborator from) {
        return new GitHubCopilotSpaceUserCollaboratorBuilder()
                .name(from.name())
                .email(from.email())
                .login(from.login())
                .id(from.id())
                .nodeId(from.nodeId())
                .avatarUrl(from.avatarUrl())
                .gravatarId(from.gravatarId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .followersUrl(from.followersUrl())
                .followingUrl(from.followingUrl())
                .gistsUrl(from.gistsUrl())
                .starredUrl(from.starredUrl())
                .subscriptionsUrl(from.subscriptionsUrl())
                .organizationsUrl(from.organizationsUrl())
                .reposUrl(from.reposUrl())
                .eventsUrl(from.eventsUrl())
                .receivedEventsUrl(from.receivedEventsUrl())
                .type(from.type())
                .siteAdmin(from.siteAdmin())
                .starredAt(from.starredAt())
                .userViewType(from.userViewType())
                .actorType(from.actorType())
                .role(from.role());
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder userViewType(final GitHubUserViewType userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder actorType(final GitHubCopilotSpaceUserCollaboratorActorType actorType) {
        this.actorType = actorType;
        return this;
    }

    public GitHubCopilotSpaceUserCollaboratorBuilder role(final GitHubCopilotSpaceCollaboratorRole role) {
        this.role = role;
        return this;
    }

    public GitHubCopilotSpaceUserCollaborator build() {
        return new GitHubCopilotSpaceUserCollaborator(name, email, login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, starredAt, userViewType, actorType, role);
    }
}
