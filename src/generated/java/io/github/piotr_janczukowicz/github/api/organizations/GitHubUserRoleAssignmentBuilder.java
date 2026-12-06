package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserType;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubUserRoleAssignmentBuilder {

    private GitHubOrganizationRoleAssignment assignment;
    private List<GitHubTeamSimple> inheritedFrom;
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
    private GitHubUserType type;
    private boolean siteAdmin;
    private Instant starredAt;
    private GitHubUserViewType userViewType;

    private GitHubUserRoleAssignmentBuilder() {}

    public static GitHubUserRoleAssignmentBuilder builder() {
        return new GitHubUserRoleAssignmentBuilder();
    }

    public static GitHubUserRoleAssignmentBuilder builder(final GitHubUserRoleAssignment from) {
        return new GitHubUserRoleAssignmentBuilder()
                .assignment(from.assignment())
                .inheritedFrom(from.inheritedFrom())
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

    public GitHubUserRoleAssignmentBuilder assignment(final GitHubOrganizationRoleAssignment assignment) {
        this.assignment = assignment;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder inheritedFrom(final List<GitHubTeamSimple> inheritedFrom) {
        this.inheritedFrom = inheritedFrom;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder type(final GitHubUserType type) {
        this.type = type;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubUserRoleAssignmentBuilder userViewType(final GitHubUserViewType userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubUserRoleAssignment build() {
        return new GitHubUserRoleAssignment(assignment, inheritedFrom, name, email, login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, starredAt, userViewType);
    }
}
