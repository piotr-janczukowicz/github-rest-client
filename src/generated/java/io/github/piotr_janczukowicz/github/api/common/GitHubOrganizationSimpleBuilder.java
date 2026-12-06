package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationSimpleBuilder {

    private String login;
    private long id;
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

    private GitHubOrganizationSimpleBuilder() {}

    public static GitHubOrganizationSimpleBuilder builder() {
        return new GitHubOrganizationSimpleBuilder();
    }

    public static GitHubOrganizationSimpleBuilder builder(final GitHubOrganizationSimple from) {
        return new GitHubOrganizationSimpleBuilder()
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
                .description(from.description());
    }

    public GitHubOrganizationSimpleBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubOrganizationSimpleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubOrganizationSimpleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubOrganizationSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubOrganizationSimpleBuilder reposUrl(final String reposUrl) {
        this.reposUrl = reposUrl;
        return this;
    }

    public GitHubOrganizationSimpleBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubOrganizationSimpleBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubOrganizationSimpleBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubOrganizationSimpleBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubOrganizationSimpleBuilder publicMembersUrl(final String publicMembersUrl) {
        this.publicMembersUrl = publicMembersUrl;
        return this;
    }

    public GitHubOrganizationSimpleBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitHubOrganizationSimpleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubOrganizationSimple build() {
        return new GitHubOrganizationSimple(login, id, nodeId, url, reposUrl, eventsUrl, hooksUrl, issuesUrl, membersUrl, publicMembersUrl, avatarUrl, description);
    }
}
