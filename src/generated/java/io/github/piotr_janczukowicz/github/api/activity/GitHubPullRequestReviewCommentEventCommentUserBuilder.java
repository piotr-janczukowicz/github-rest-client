package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentEventCommentUserBuilder {

    private String avatarUrl;
    private Boolean deleted;
    private String email;
    private String eventsUrl;
    private String followersUrl;
    private String followingUrl;
    private String gistsUrl;
    private String gravatarId;
    private String htmlUrl;
    private Long id;
    private String login;
    private String name;
    private String nodeId;
    private String organizationsUrl;
    private String receivedEventsUrl;
    private String reposUrl;
    private Boolean siteAdmin;
    private String starredUrl;
    private String subscriptionsUrl;
    private GitHubPullRequestReviewCommentEventCommentUserType type;
    private String url;
    private String userViewType;

    private GitHubPullRequestReviewCommentEventCommentUserBuilder() {}

    public static GitHubPullRequestReviewCommentEventCommentUserBuilder builder() {
        return new GitHubPullRequestReviewCommentEventCommentUserBuilder();
    }

    public static GitHubPullRequestReviewCommentEventCommentUserBuilder builder(final GitHubPullRequestReviewCommentEventCommentUser from) {
        return new GitHubPullRequestReviewCommentEventCommentUserBuilder()
                .avatarUrl(from.avatarUrl())
                .deleted(from.deleted())
                .email(from.email())
                .eventsUrl(from.eventsUrl())
                .followersUrl(from.followersUrl())
                .followingUrl(from.followingUrl())
                .gistsUrl(from.gistsUrl())
                .gravatarId(from.gravatarId())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .login(from.login())
                .name(from.name())
                .nodeId(from.nodeId())
                .organizationsUrl(from.organizationsUrl())
                .receivedEventsUrl(from.receivedEventsUrl())
                .reposUrl(from.reposUrl())
                .siteAdmin(from.siteAdmin())
                .starredUrl(from.starredUrl())
                .subscriptionsUrl(from.subscriptionsUrl())
                .type(from.type())
                .url(from.url())
                .userViewType(from.userViewType());
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder siteAdmin(final Boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder type(final GitHubPullRequestReviewCommentEventCommentUserType type) {
        this.type = type;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUserBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentUser build() {
        return new GitHubPullRequestReviewCommentEventCommentUser(avatarUrl, deleted, email, eventsUrl, followersUrl, followingUrl, gistsUrl, gravatarId, htmlUrl, id, login, name, nodeId, organizationsUrl, receivedEventsUrl, reposUrl, siteAdmin, starredUrl, subscriptionsUrl, type, url, userViewType);
    }
}
