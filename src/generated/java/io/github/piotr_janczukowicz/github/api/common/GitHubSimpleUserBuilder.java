package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubSimpleUserBuilder {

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

    private GitHubSimpleUserBuilder() {}

    public static GitHubSimpleUserBuilder builder() {
        return new GitHubSimpleUserBuilder();
    }

    public static GitHubSimpleUserBuilder builder(final GitHubSimpleUser from) {
        return new GitHubSimpleUserBuilder()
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
                .userViewType(from.userViewType());
    }

    public GitHubSimpleUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSimpleUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubSimpleUserBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubSimpleUserBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubSimpleUserBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubSimpleUserBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubSimpleUserBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubSimpleUserBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubSimpleUserBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSimpleUserBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubSimpleUserBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubSimpleUserBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubSimpleUserBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubSimpleUserBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubSimpleUserBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubSimpleUserBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubSimpleUserBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubSimpleUserBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubSimpleUserBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubSimpleUserBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubSimpleUserBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubSimpleUserBuilder userViewType(final GitHubUserViewType userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubSimpleUser build() {
        return new GitHubSimpleUser(name, email, login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, starredAt, userViewType);
    }
}
