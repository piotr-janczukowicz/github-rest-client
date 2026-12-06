package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;

@Generated
public final class GitHubTeamMemberBuilder {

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
    private GitHubTeamRole role;
    private Boolean inherited;

    private GitHubTeamMemberBuilder() {}

    public static GitHubTeamMemberBuilder builder() {
        return new GitHubTeamMemberBuilder();
    }

    public static GitHubTeamMemberBuilder builder(final GitHubTeamMember from) {
        return new GitHubTeamMemberBuilder()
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
                .role(from.role())
                .inherited(from.inherited());
    }

    public GitHubTeamMemberBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTeamMemberBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubTeamMemberBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubTeamMemberBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubTeamMemberBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubTeamMemberBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubTeamMemberBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubTeamMemberBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubTeamMemberBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubTeamMemberBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubTeamMemberBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubTeamMemberBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubTeamMemberBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubTeamMemberBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubTeamMemberBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubTeamMemberBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubTeamMemberBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubTeamMemberBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubTeamMemberBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubTeamMemberBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubTeamMemberBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubTeamMemberBuilder userViewType(final GitHubUserViewType userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubTeamMemberBuilder role(final GitHubTeamRole role) {
        this.role = role;
        return this;
    }

    public GitHubTeamMemberBuilder inherited(final Boolean inherited) {
        this.inherited = inherited;
        return this;
    }

    public GitHubTeamMember build() {
        return new GitHubTeamMember(name, email, login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, starredAt, userViewType, role, inherited);
    }
}
