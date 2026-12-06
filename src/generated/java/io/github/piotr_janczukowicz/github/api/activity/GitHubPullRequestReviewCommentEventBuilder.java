package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentEventBuilder {

    private String action;
    private GitHubPullRequestEventPullRequest pullRequest;
    private GitHubPullRequestReviewCommentEventComment comment;

    private GitHubPullRequestReviewCommentEventBuilder() {}

    public static GitHubPullRequestReviewCommentEventBuilder builder() {
        return new GitHubPullRequestReviewCommentEventBuilder();
    }

    public static GitHubPullRequestReviewCommentEventBuilder builder(final GitHubPullRequestReviewCommentEvent from) {
        return new GitHubPullRequestReviewCommentEventBuilder()
                .action(from.action())
                .pullRequest(from.pullRequest())
                .comment(from.comment());
    }

    public GitHubPullRequestReviewCommentEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubPullRequestReviewCommentEventBuilder pullRequest(final GitHubPullRequestEventPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubPullRequestReviewCommentEventBuilder comment(final GitHubPullRequestReviewCommentEventComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubPullRequestReviewCommentEvent build() {
        return new GitHubPullRequestReviewCommentEvent(action, pullRequest, comment);
    }
}
