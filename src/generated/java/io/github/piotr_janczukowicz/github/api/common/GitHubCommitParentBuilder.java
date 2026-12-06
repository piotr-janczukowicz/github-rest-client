package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitParentBuilder {

    private String sha;
    private String url;
    private String htmlUrl;

    private GitHubCommitParentBuilder() {}

    public static GitHubCommitParentBuilder builder() {
        return new GitHubCommitParentBuilder();
    }

    public static GitHubCommitParentBuilder builder(final GitHubCommitParent from) {
        return new GitHubCommitParentBuilder()
                .sha(from.sha())
                .url(from.url())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubCommitParentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCommitParentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitParentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCommitParent build() {
        return new GitHubCommitParent(sha, url, htmlUrl);
    }
}
