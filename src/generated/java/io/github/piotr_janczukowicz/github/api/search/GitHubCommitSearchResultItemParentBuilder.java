package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitSearchResultItemParentBuilder {

    private String url;
    private String htmlUrl;
    private String sha;

    private GitHubCommitSearchResultItemParentBuilder() {}

    public static GitHubCommitSearchResultItemParentBuilder builder() {
        return new GitHubCommitSearchResultItemParentBuilder();
    }

    public static GitHubCommitSearchResultItemParentBuilder builder(final GitHubCommitSearchResultItemParent from) {
        return new GitHubCommitSearchResultItemParentBuilder()
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .sha(from.sha());
    }

    public GitHubCommitSearchResultItemParentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitSearchResultItemParentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCommitSearchResultItemParentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCommitSearchResultItemParent build() {
        return new GitHubCommitSearchResultItemParent(url, htmlUrl, sha);
    }
}
