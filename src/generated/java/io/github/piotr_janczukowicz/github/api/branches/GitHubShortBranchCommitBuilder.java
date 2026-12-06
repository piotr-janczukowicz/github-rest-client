package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubShortBranchCommitBuilder {

    private String sha;
    private String url;

    private GitHubShortBranchCommitBuilder() {}

    public static GitHubShortBranchCommitBuilder builder() {
        return new GitHubShortBranchCommitBuilder();
    }

    public static GitHubShortBranchCommitBuilder builder(final GitHubShortBranchCommit from) {
        return new GitHubShortBranchCommitBuilder()
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubShortBranchCommitBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubShortBranchCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubShortBranchCommit build() {
        return new GitHubShortBranchCommit(sha, url);
    }
}
