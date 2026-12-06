package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewEventBuilder {

    private String action;
    private GitHubPullRequestReviewEventReview review;
    private GitHubPullRequestEventPullRequest pullRequest;

    private GitHubPullRequestReviewEventBuilder() {}

    public static GitHubPullRequestReviewEventBuilder builder() {
        return new GitHubPullRequestReviewEventBuilder();
    }

    public static GitHubPullRequestReviewEventBuilder builder(final GitHubPullRequestReviewEvent from) {
        return new GitHubPullRequestReviewEventBuilder()
                .action(from.action())
                .review(from.review())
                .pullRequest(from.pullRequest());
    }

    public GitHubPullRequestReviewEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubPullRequestReviewEventBuilder review(final GitHubPullRequestReviewEventReview review) {
        this.review = review;
        return this;
    }

    public GitHubPullRequestReviewEventBuilder pullRequest(final GitHubPullRequestEventPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubPullRequestReviewEvent build() {
        return new GitHubPullRequestReviewEvent(action, review, pullRequest);
    }
}
