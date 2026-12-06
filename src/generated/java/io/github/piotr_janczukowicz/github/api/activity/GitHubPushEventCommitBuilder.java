package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPushEventCommitBuilder {

    private String sha;
    private String message;
    private GitHubPushEventCommitAuthor author;
    private String url;
    private Boolean distinct;

    private GitHubPushEventCommitBuilder() {}

    public static GitHubPushEventCommitBuilder builder() {
        return new GitHubPushEventCommitBuilder();
    }

    public static GitHubPushEventCommitBuilder builder(final GitHubPushEventCommit from) {
        return new GitHubPushEventCommitBuilder()
                .sha(from.sha())
                .message(from.message())
                .author(from.author())
                .url(from.url())
                .distinct(from.distinct());
    }

    public GitHubPushEventCommitBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubPushEventCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubPushEventCommitBuilder author(final GitHubPushEventCommitAuthor author) {
        this.author = author;
        return this;
    }

    public GitHubPushEventCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPushEventCommitBuilder distinct(final Boolean distinct) {
        this.distinct = distinct;
        return this;
    }

    public GitHubPushEventCommit build() {
        return new GitHubPushEventCommit(sha, message, author, url, distinct);
    }
}
