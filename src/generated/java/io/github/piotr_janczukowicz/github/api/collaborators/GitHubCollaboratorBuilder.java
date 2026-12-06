package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCollaboratorBuilder {

    private String login;
    private long id;
    private String email;
    private String name;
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
    private GitHubCollaboratorPermissions permissions;
    private String roleName;
    private String userViewType;

    private GitHubCollaboratorBuilder() {}

    public static GitHubCollaboratorBuilder builder() {
        return new GitHubCollaboratorBuilder();
    }

    public static GitHubCollaboratorBuilder builder(final GitHubCollaborator from) {
        return new GitHubCollaboratorBuilder()
                .login(from.login())
                .id(from.id())
                .email(from.email())
                .name(from.name())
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
                .permissions(from.permissions())
                .roleName(from.roleName())
                .userViewType(from.userViewType());
    }

    public GitHubCollaboratorBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubCollaboratorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCollaboratorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubCollaboratorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCollaboratorBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCollaboratorBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubCollaboratorBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubCollaboratorBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCollaboratorBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCollaboratorBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubCollaboratorBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubCollaboratorBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubCollaboratorBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubCollaboratorBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubCollaboratorBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubCollaboratorBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubCollaboratorBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubCollaboratorBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubCollaboratorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubCollaboratorBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubCollaboratorBuilder permissions(final GitHubCollaboratorPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubCollaboratorBuilder roleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubCollaboratorBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubCollaborator build() {
        return new GitHubCollaborator(login, id, email, name, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, permissions, roleName, userViewType);
    }
}
