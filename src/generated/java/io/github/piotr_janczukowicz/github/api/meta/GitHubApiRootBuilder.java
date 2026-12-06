package io.github.piotr_janczukowicz.github.api.meta;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubApiRootBuilder {

    private String currentUserUrl;
    private String currentUserAuthorizationsHtmlUrl;
    private String codeSearchUrl;
    private String commitSearchUrl;
    private String emailsUrl;
    private String emojisUrl;
    private String eventsUrl;
    private String feedsUrl;
    private String followersUrl;
    private String followingUrl;
    private String gistsUrl;
    private String issueSearchUrl;
    private String issuesUrl;
    private String keysUrl;
    private String labelSearchUrl;
    private String notificationsUrl;
    private String organizationUrl;
    private String organizationRepositoriesUrl;
    private String organizationTeamsUrl;
    private String publicGistsUrl;
    private String rateLimitUrl;
    private String repositoryUrl;
    private String repositorySearchUrl;
    private String currentUserRepositoriesUrl;
    private String starredUrl;
    private String starredGistsUrl;
    private String topicSearchUrl;
    private String userUrl;
    private String userOrganizationsUrl;
    private String userRepositoriesUrl;
    private String userSearchUrl;

    private GitHubApiRootBuilder() {}

    public static GitHubApiRootBuilder builder() {
        return new GitHubApiRootBuilder();
    }

    public static GitHubApiRootBuilder builder(final GitHubApiRoot from) {
        return new GitHubApiRootBuilder()
                .currentUserUrl(from.currentUserUrl())
                .currentUserAuthorizationsHtmlUrl(from.currentUserAuthorizationsHtmlUrl())
                .codeSearchUrl(from.codeSearchUrl())
                .commitSearchUrl(from.commitSearchUrl())
                .emailsUrl(from.emailsUrl())
                .emojisUrl(from.emojisUrl())
                .eventsUrl(from.eventsUrl())
                .feedsUrl(from.feedsUrl())
                .followersUrl(from.followersUrl())
                .followingUrl(from.followingUrl())
                .gistsUrl(from.gistsUrl())
                .issueSearchUrl(from.issueSearchUrl())
                .issuesUrl(from.issuesUrl())
                .keysUrl(from.keysUrl())
                .labelSearchUrl(from.labelSearchUrl())
                .notificationsUrl(from.notificationsUrl())
                .organizationUrl(from.organizationUrl())
                .organizationRepositoriesUrl(from.organizationRepositoriesUrl())
                .organizationTeamsUrl(from.organizationTeamsUrl())
                .publicGistsUrl(from.publicGistsUrl())
                .rateLimitUrl(from.rateLimitUrl())
                .repositoryUrl(from.repositoryUrl())
                .repositorySearchUrl(from.repositorySearchUrl())
                .currentUserRepositoriesUrl(from.currentUserRepositoriesUrl())
                .starredUrl(from.starredUrl())
                .starredGistsUrl(from.starredGistsUrl())
                .topicSearchUrl(from.topicSearchUrl())
                .userUrl(from.userUrl())
                .userOrganizationsUrl(from.userOrganizationsUrl())
                .userRepositoriesUrl(from.userRepositoriesUrl())
                .userSearchUrl(from.userSearchUrl());
    }

    public GitHubApiRootBuilder currentUserUrl(final String currentUserUrl) {
        this.currentUserUrl = currentUserUrl;
        return this;
    }

    public GitHubApiRootBuilder currentUserAuthorizationsHtmlUrl(final String currentUserAuthorizationsHtmlUrl) {
        this.currentUserAuthorizationsHtmlUrl = currentUserAuthorizationsHtmlUrl;
        return this;
    }

    public GitHubApiRootBuilder codeSearchUrl(final String codeSearchUrl) {
        this.codeSearchUrl = codeSearchUrl;
        return this;
    }

    public GitHubApiRootBuilder commitSearchUrl(final String commitSearchUrl) {
        this.commitSearchUrl = commitSearchUrl;
        return this;
    }

    public GitHubApiRootBuilder emailsUrl(final String emailsUrl) {
        this.emailsUrl = emailsUrl;
        return this;
    }

    public GitHubApiRootBuilder emojisUrl(final String emojisUrl) {
        this.emojisUrl = emojisUrl;
        return this;
    }

    public GitHubApiRootBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubApiRootBuilder feedsUrl(final String feedsUrl) {
        this.feedsUrl = feedsUrl;
        return this;
    }

    public GitHubApiRootBuilder followersUrl(final String followersUrl) {
        this.followersUrl = followersUrl;
        return this;
    }

    public GitHubApiRootBuilder followingUrl(final String followingUrl) {
        this.followingUrl = followingUrl;
        return this;
    }

    public GitHubApiRootBuilder gistsUrl(final String gistsUrl) {
        this.gistsUrl = gistsUrl;
        return this;
    }

    public GitHubApiRootBuilder issueSearchUrl(final String issueSearchUrl) {
        this.issueSearchUrl = issueSearchUrl;
        return this;
    }

    public GitHubApiRootBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubApiRootBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubApiRootBuilder labelSearchUrl(final String labelSearchUrl) {
        this.labelSearchUrl = labelSearchUrl;
        return this;
    }

    public GitHubApiRootBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubApiRootBuilder organizationUrl(final String organizationUrl) {
        this.organizationUrl = organizationUrl;
        return this;
    }

    public GitHubApiRootBuilder organizationRepositoriesUrl(final String organizationRepositoriesUrl) {
        this.organizationRepositoriesUrl = organizationRepositoriesUrl;
        return this;
    }

    public GitHubApiRootBuilder organizationTeamsUrl(final String organizationTeamsUrl) {
        this.organizationTeamsUrl = organizationTeamsUrl;
        return this;
    }

    public GitHubApiRootBuilder publicGistsUrl(final String publicGistsUrl) {
        this.publicGistsUrl = publicGistsUrl;
        return this;
    }

    public GitHubApiRootBuilder rateLimitUrl(final String rateLimitUrl) {
        this.rateLimitUrl = rateLimitUrl;
        return this;
    }

    public GitHubApiRootBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubApiRootBuilder repositorySearchUrl(final String repositorySearchUrl) {
        this.repositorySearchUrl = repositorySearchUrl;
        return this;
    }

    public GitHubApiRootBuilder currentUserRepositoriesUrl(final String currentUserRepositoriesUrl) {
        this.currentUserRepositoriesUrl = currentUserRepositoriesUrl;
        return this;
    }

    public GitHubApiRootBuilder starredUrl(final String starredUrl) {
        this.starredUrl = starredUrl;
        return this;
    }

    public GitHubApiRootBuilder starredGistsUrl(final String starredGistsUrl) {
        this.starredGistsUrl = starredGistsUrl;
        return this;
    }

    public GitHubApiRootBuilder topicSearchUrl(final String topicSearchUrl) {
        this.topicSearchUrl = topicSearchUrl;
        return this;
    }

    public GitHubApiRootBuilder userUrl(final String userUrl) {
        this.userUrl = userUrl;
        return this;
    }

    public GitHubApiRootBuilder userOrganizationsUrl(final String userOrganizationsUrl) {
        this.userOrganizationsUrl = userOrganizationsUrl;
        return this;
    }

    public GitHubApiRootBuilder userRepositoriesUrl(final String userRepositoriesUrl) {
        this.userRepositoriesUrl = userRepositoriesUrl;
        return this;
    }

    public GitHubApiRootBuilder userSearchUrl(final String userSearchUrl) {
        this.userSearchUrl = userSearchUrl;
        return this;
    }

    public GitHubApiRoot build() {
        return new GitHubApiRoot(currentUserUrl, currentUserAuthorizationsHtmlUrl, codeSearchUrl, commitSearchUrl, emailsUrl, emojisUrl, eventsUrl, feedsUrl, followersUrl, followingUrl, gistsUrl, issueSearchUrl, issuesUrl, keysUrl, labelSearchUrl, notificationsUrl, organizationUrl, organizationRepositoriesUrl, organizationTeamsUrl, publicGistsUrl, rateLimitUrl, repositoryUrl, repositorySearchUrl, currentUserRepositoriesUrl, starredUrl, starredGistsUrl, topicSearchUrl, userUrl, userOrganizationsUrl, userRepositoriesUrl, userSearchUrl);
    }
}
