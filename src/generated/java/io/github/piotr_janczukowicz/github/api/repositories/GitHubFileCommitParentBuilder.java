package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubFileCommitParentBuilder {

    private String url;
    private String htmlUrl;
    private String sha;

    private GitHubFileCommitParentBuilder() {}

    public static GitHubFileCommitParentBuilder builder() {
        return new GitHubFileCommitParentBuilder();
    }

    public static GitHubFileCommitParentBuilder builder(final GitHubFileCommitParent from) {
        return new GitHubFileCommitParentBuilder()
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .sha(from.sha());
    }

    public GitHubFileCommitParentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubFileCommitParentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubFileCommitParentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubFileCommitParent build() {
        return new GitHubFileCommitParent(url, htmlUrl, sha);
    }
}
