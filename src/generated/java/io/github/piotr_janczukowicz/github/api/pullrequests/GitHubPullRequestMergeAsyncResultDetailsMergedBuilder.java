package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestMergeAsyncResultDetailsMergedBuilder {

    private String message;
    private String sha;

    private GitHubPullRequestMergeAsyncResultDetailsMergedBuilder() {}

    public static GitHubPullRequestMergeAsyncResultDetailsMergedBuilder builder() {
        return new GitHubPullRequestMergeAsyncResultDetailsMergedBuilder();
    }

    public static GitHubPullRequestMergeAsyncResultDetailsMergedBuilder builder(final GitHubPullRequestMergeAsyncResultDetailsMerged from) {
        return new GitHubPullRequestMergeAsyncResultDetailsMergedBuilder()
                .message(from.message())
                .sha(from.sha());
    }

    public GitHubPullRequestMergeAsyncResultDetailsMergedBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubPullRequestMergeAsyncResultDetailsMergedBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubPullRequestMergeAsyncResultDetailsMerged build() {
        return new GitHubPullRequestMergeAsyncResultDetailsMerged(message, sha);
    }
}
