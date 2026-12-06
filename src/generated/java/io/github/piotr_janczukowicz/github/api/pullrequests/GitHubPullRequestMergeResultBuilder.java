package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestMergeResultBuilder {

    private String sha;
    private boolean merged;
    private String message;

    private GitHubPullRequestMergeResultBuilder() {}

    public static GitHubPullRequestMergeResultBuilder builder() {
        return new GitHubPullRequestMergeResultBuilder();
    }

    public static GitHubPullRequestMergeResultBuilder builder(final GitHubPullRequestMergeResult from) {
        return new GitHubPullRequestMergeResultBuilder()
                .sha(from.sha())
                .merged(from.merged())
                .message(from.message());
    }

    public GitHubPullRequestMergeResultBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubPullRequestMergeResultBuilder merged(final boolean merged) {
        this.merged = merged;
        return this;
    }

    public GitHubPullRequestMergeResultBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubPullRequestMergeResult build() {
        return new GitHubPullRequestMergeResult(sha, merged, message);
    }
}
