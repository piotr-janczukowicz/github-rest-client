package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPorterAuthorBuilder {

    private long id;
    private String remoteId;
    private String remoteName;
    private String email;
    private String name;
    private String url;
    private String importUrl;

    private GitHubPorterAuthorBuilder() {}

    public static GitHubPorterAuthorBuilder builder() {
        return new GitHubPorterAuthorBuilder();
    }

    public static GitHubPorterAuthorBuilder builder(final GitHubPorterAuthor from) {
        return new GitHubPorterAuthorBuilder()
                .id(from.id())
                .remoteId(from.remoteId())
                .remoteName(from.remoteName())
                .email(from.email())
                .name(from.name())
                .url(from.url())
                .importUrl(from.importUrl());
    }

    public GitHubPorterAuthorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPorterAuthorBuilder remoteId(final String remoteId) {
        this.remoteId = remoteId;
        return this;
    }

    public GitHubPorterAuthorBuilder remoteName(final String remoteName) {
        this.remoteName = remoteName;
        return this;
    }

    public GitHubPorterAuthorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubPorterAuthorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPorterAuthorBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPorterAuthorBuilder importUrl(final String importUrl) {
        this.importUrl = importUrl;
        return this;
    }

    public GitHubPorterAuthor build() {
        return new GitHubPorterAuthor(id, remoteId, remoteName, email, name, url, importUrl);
    }
}
