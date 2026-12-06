package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPreReceiveHookScriptRepositoryBuilder {

    private Long id;
    private String fullName;
    private String url;
    private String htmlUrl;

    private GitHubPreReceiveHookScriptRepositoryBuilder() {}

    public static GitHubPreReceiveHookScriptRepositoryBuilder builder() {
        return new GitHubPreReceiveHookScriptRepositoryBuilder();
    }

    public static GitHubPreReceiveHookScriptRepositoryBuilder builder(final GitHubPreReceiveHookScriptRepository from) {
        return new GitHubPreReceiveHookScriptRepositoryBuilder()
                .id(from.id())
                .fullName(from.fullName())
                .url(from.url())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubPreReceiveHookScriptRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPreReceiveHookScriptRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubPreReceiveHookScriptRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPreReceiveHookScriptRepositoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPreReceiveHookScriptRepository build() {
        return new GitHubPreReceiveHookScriptRepository(id, fullName, url, htmlUrl);
    }
}
