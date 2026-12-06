package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBranchShortCommitBuilder {

    private String sha;
    private String url;

    private GitHubBranchShortCommitBuilder() {}

    public static GitHubBranchShortCommitBuilder builder() {
        return new GitHubBranchShortCommitBuilder();
    }

    public static GitHubBranchShortCommitBuilder builder(final GitHubBranchShortCommit from) {
        return new GitHubBranchShortCommitBuilder()
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubBranchShortCommitBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubBranchShortCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubBranchShortCommit build() {
        return new GitHubBranchShortCommit(sha, url);
    }
}
