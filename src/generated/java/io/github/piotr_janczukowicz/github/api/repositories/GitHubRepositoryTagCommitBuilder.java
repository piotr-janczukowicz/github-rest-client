package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryTagCommitBuilder {

    private String sha;
    private String url;

    private GitHubRepositoryTagCommitBuilder() {}

    public static GitHubRepositoryTagCommitBuilder builder() {
        return new GitHubRepositoryTagCommitBuilder();
    }

    public static GitHubRepositoryTagCommitBuilder builder(final GitHubRepositoryTagCommit from) {
        return new GitHubRepositoryTagCommitBuilder()
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubRepositoryTagCommitBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubRepositoryTagCommitBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubRepositoryTagCommit build() {
        return new GitHubRepositoryTagCommit(sha, url);
    }
}
