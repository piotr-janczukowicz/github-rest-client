package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitTreeBuilder {

    private String sha;
    private String url;

    private GitHubCommitTreeBuilder() {}

    public static GitHubCommitTreeBuilder builder() {
        return new GitHubCommitTreeBuilder();
    }

    public static GitHubCommitTreeBuilder builder(final GitHubCommitTree from) {
        return new GitHubCommitTreeBuilder()
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubCommitTreeBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCommitTreeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitTree build() {
        return new GitHubCommitTree(sha, url);
    }
}
