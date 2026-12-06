package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitSearchResultItemCommitTreeBuilder {

    private String sha;
    private String url;

    private GitHubCommitSearchResultItemCommitTreeBuilder() {}

    public static GitHubCommitSearchResultItemCommitTreeBuilder builder() {
        return new GitHubCommitSearchResultItemCommitTreeBuilder();
    }

    public static GitHubCommitSearchResultItemCommitTreeBuilder builder(final GitHubCommitSearchResultItemCommitTree from) {
        return new GitHubCommitSearchResultItemCommitTreeBuilder()
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubCommitSearchResultItemCommitTreeBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCommitSearchResultItemCommitTreeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitSearchResultItemCommitTree build() {
        return new GitHubCommitSearchResultItemCommitTree(sha, url);
    }
}
