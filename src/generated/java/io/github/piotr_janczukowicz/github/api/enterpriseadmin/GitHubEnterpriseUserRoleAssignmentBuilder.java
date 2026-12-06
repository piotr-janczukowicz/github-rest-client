package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseTeam;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubEnterpriseUserRoleAssignmentBuilder {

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
    private GitHubEnterpriseRoleAssignment assignment;
    private List<GitHubEnterpriseTeam> inheritedFrom;

    private GitHubEnterpriseUserRoleAssignmentBuilder() {}

    public static GitHubEnterpriseUserRoleAssignmentBuilder builder() {
        return new GitHubEnterpriseUserRoleAssignmentBuilder();
    }

    public static GitHubEnterpriseUserRoleAssignmentBuilder builder(final GitHubEnterpriseUserRoleAssignment from) {
        return new GitHubEnterpriseUserRoleAssignmentBuilder()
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
                .assignment(from.assignment())
                .inheritedFrom(from.inheritedFrom());
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder siteAdmin(final boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder userViewType(final GitHubUserViewType userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder assignment(final GitHubEnterpriseRoleAssignment assignment) {
        this.assignment = assignment;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignmentBuilder inheritedFrom(final List<GitHubEnterpriseTeam> inheritedFrom) {
        this.inheritedFrom = inheritedFrom;
        return this;
    }

    public GitHubEnterpriseUserRoleAssignment build() {
        return new GitHubEnterpriseUserRoleAssignment(name, email, login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, starredAt, userViewType, assignment, inheritedFrom);
    }
}
