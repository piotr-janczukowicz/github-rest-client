package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubFileCommitTreeBuilder {

    private String url;
    private String sha;

    private GitHubFileCommitTreeBuilder() {}

    public static GitHubFileCommitTreeBuilder builder() {
        return new GitHubFileCommitTreeBuilder();
    }

    public static GitHubFileCommitTreeBuilder builder(final GitHubFileCommitTree from) {
        return new GitHubFileCommitTreeBuilder()
                .url(from.url())
                .sha(from.sha());
    }

    public GitHubFileCommitTreeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubFileCommitTreeBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubFileCommitTree build() {
        return new GitHubFileCommitTree(url, sha);
    }
}
