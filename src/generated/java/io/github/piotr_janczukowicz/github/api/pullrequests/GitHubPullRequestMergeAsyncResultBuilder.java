package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestMergeAsyncResultBuilder {

    private GitHubPullRequestMergeAsyncStatus status;
    private GitHubPullRequestMergeAsyncResultDetails details;

    private GitHubPullRequestMergeAsyncResultBuilder() {}

    public static GitHubPullRequestMergeAsyncResultBuilder builder() {
        return new GitHubPullRequestMergeAsyncResultBuilder();
    }

    public static GitHubPullRequestMergeAsyncResultBuilder builder(final GitHubPullRequestMergeAsyncResult from) {
        return new GitHubPullRequestMergeAsyncResultBuilder()
                .status(from.status())
                .details(from.details());
    }

    public GitHubPullRequestMergeAsyncResultBuilder status(final GitHubPullRequestMergeAsyncStatus status) {
        this.status = status;
        return this;
    }

    public GitHubPullRequestMergeAsyncResultBuilder details(final GitHubPullRequestMergeAsyncResultDetails details) {
        this.details = details;
        return this;
    }

    public GitHubPullRequestMergeAsyncResult build() {
        return new GitHubPullRequestMergeAsyncResult(status, details);
    }
}
