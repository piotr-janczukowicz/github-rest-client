package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGitCommitParentBuilder {

    private String sha;
    private String url;
    private String htmlUrl;

    private GitHubGitCommitParentBuilder() {}

    public static GitHubGitCommitParentBuilder builder() {
        return new GitHubGitCommitParentBuilder();
    }

    public static GitHubGitCommitParentBuilder builder(final GitHubGitCommitParent from) {
        return new GitHubGitCommitParentBuilder()
                .sha(from.sha())
                .url(from.url())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubGitCommitParentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubGitCommitParentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGitCommitParentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubGitCommitParent build() {
        return new GitHubGitCommitParent(sha, url, htmlUrl);
    }
}
