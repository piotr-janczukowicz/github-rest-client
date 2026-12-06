package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBranchRestrictionPolicyUserBuilder {

    private String login;
    private Long id;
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
    private Boolean siteAdmin;
    private String userViewType;

    private GitHubBranchRestrictionPolicyUserBuilder() {}

    public static GitHubBranchRestrictionPolicyUserBuilder builder() {
        return new GitHubBranchRestrictionPolicyUserBuilder();
    }

    public static GitHubBranchRestrictionPolicyUserBuilder builder(final GitHubBranchRestrictionPolicyUser from) {
        return new GitHubBranchRestrictionPolicyUserBuilder()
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
                .userViewType(from.userViewType());
    }

    public GitHubBranchRestrictionPolicyUserBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder siteAdmin(final Boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubBranchRestrictionPolicyUserBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubBranchRestrictionPolicyUser build() {
        return new GitHubBranchRestrictionPolicyUser(login, id, nodeId, avatarUrl, gravatarId, url, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, reposUrl, eventsUrl, receivedEventsUrl, type, siteAdmin, userViewType);
    }
}
