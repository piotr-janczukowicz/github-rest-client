package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodespacePullRequestBuilder {

    private int pullRequestNumber;
    private long repositoryId;

    private GitHubCodespacePullRequestBuilder() {}

    public static GitHubCodespacePullRequestBuilder builder() {
        return new GitHubCodespacePullRequestBuilder();
    }

    public static GitHubCodespacePullRequestBuilder builder(final GitHubCodespacePullRequest from) {
        return new GitHubCodespacePullRequestBuilder()
                .pullRequestNumber(from.pullRequestNumber())
                .repositoryId(from.repositoryId());
    }

    public GitHubCodespacePullRequestBuilder pullRequestNumber(final int pullRequestNumber) {
        this.pullRequestNumber = pullRequestNumber;
        return this;
    }

    public GitHubCodespacePullRequestBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCodespacePullRequest build() {
        return new GitHubCodespacePullRequest(pullRequestNumber, repositoryId);
    }
}
