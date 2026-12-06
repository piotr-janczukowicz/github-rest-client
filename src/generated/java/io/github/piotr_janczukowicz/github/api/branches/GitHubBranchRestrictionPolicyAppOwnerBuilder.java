package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBranchRestrictionPolicyAppOwnerBuilder {

    private String login;
    private Long id;
    private String nodeId;
    private String url;
    private String reposUrl;
    private String eventsUrl;
    private String hooksUrl;
    private String issuesUrl;
    private String membersUrl;
    private String publicMembersUrl;
    private String avatarUrl;
    private String description;
    private String gravatarId;
    private String htmlUrl;
    private String followersUrl;
    private String followingUrl;
    private String gistsUrl;
    private String starredUrl;
    private String subscriptionsUrl;
    private String organizationsUrl;
    private String receivedEventsUrl;
    private String type;
    private Boolean siteAdmin;
    private String userViewType;

    private GitHubBranchRestrictionPolicyAppOwnerBuilder() {}

    public static GitHubBranchRestrictionPolicyAppOwnerBuilder builder() {
        return new GitHubBranchRestrictionPolicyAppOwnerBuilder();
    }

    public static GitHubBranchRestrictionPolicyAppOwnerBuilder builder(final GitHubBranchRestrictionPolicyAppOwner from) {
        return new GitHubBranchRestrictionPolicyAppOwnerBuilder()
                .login(from.login())
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .reposUrl(from.reposUrl())
                .eventsUrl(from.eventsUrl())
                .hooksUrl(from.hooksUrl())
                .issuesUrl(from.issuesUrl())
                .membersUrl(from.membersUrl())
                .publicMembersUrl(from.publicMembersUrl())
                .avatarUrl(from.avatarUrl())
                .description(from.description())
                .gravatarId(from.gravatarId())
                .htmlUrl(from.htmlUrl())
                .followersUrl(from.followersUrl())
                .followingUrl(from.followingUrl())
                .gistsUrl(from.gistsUrl())
                .starredUrl(from.starredUrl())
                .subscriptionsUrl(from.subscriptionsUrl())
                .organizationsUrl(from.organizationsUrl())
                .receivedEventsUrl(from.receivedEventsUrl())
                .type(from.type())
                .siteAdmin(from.siteAdmin())
                .userViewType(from.userViewType());
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder publicMembersUrl(final String publicMembersUrl) {
        this.publicMembersUrl = publicMembersUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder gravatarId(final String gravatarId) {
        this.gravatarId = gravatarId;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder subscriptionsUrl(final String subscriptionsUrl) {
        this.subscriptionsUrl = subscriptionsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder organizationsUrl(final String organizationsUrl) {
        this.organizationsUrl = organizationsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder receivedEventsUrl(final String receivedEventsUrl) {
        this.receivedEventsUrl = receivedEventsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder siteAdmin(final Boolean siteAdmin) {
        this.siteAdmin = siteAdmin;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwnerBuilder userViewType(final String userViewType) {
        this.userViewType = userViewType;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppOwner build() {
        return new GitHubBranchRestrictionPolicyAppOwner(login, id, nodeId, url, reposUrl, eventsUrl, hooksUrl, issuesUrl, membersUrl, publicMembersUrl, avatarUrl, description, gravatarId, htmlUrl, followersUrl, followingUrl, gistsUrl, starredUrl, subscriptionsUrl, organizationsUrl, receivedEventsUrl, type, siteAdmin, userViewType);
    }
}
