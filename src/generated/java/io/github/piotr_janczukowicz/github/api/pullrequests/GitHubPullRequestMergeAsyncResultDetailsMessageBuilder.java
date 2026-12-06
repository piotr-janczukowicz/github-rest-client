package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestMergeAsyncResultDetailsMessageBuilder {

    private String message;

    private GitHubPullRequestMergeAsyncResultDetailsMessageBuilder() {}

    public static GitHubPullRequestMergeAsyncResultDetailsMessageBuilder builder() {
        return new GitHubPullRequestMergeAsyncResultDetailsMessageBuilder();
    }

    public static GitHubPullRequestMergeAsyncResultDetailsMessageBuilder builder(final GitHubPullRequestMergeAsyncResultDetailsMessage from) {
        return new GitHubPullRequestMergeAsyncResultDetailsMessageBuilder()
                .message(from.message());
    }

    public GitHubPullRequestMergeAsyncResultDetailsMessageBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubPullRequestMergeAsyncResultDetailsMessage build() {
        return new GitHubPullRequestMergeAsyncResultDetailsMessage(message);
    }
}
