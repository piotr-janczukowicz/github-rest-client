package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueEventDismissedReviewBuilder {

    private String state;
    private long reviewId;
    private String dismissalMessage;
    private String dismissalCommitId;

    private GitHubIssueEventDismissedReviewBuilder() {}

    public static GitHubIssueEventDismissedReviewBuilder builder() {
        return new GitHubIssueEventDismissedReviewBuilder();
    }

    public static GitHubIssueEventDismissedReviewBuilder builder(final GitHubIssueEventDismissedReview from) {
        return new GitHubIssueEventDismissedReviewBuilder()
                .state(from.state())
                .reviewId(from.reviewId())
                .dismissalMessage(from.dismissalMessage())
                .dismissalCommitId(from.dismissalCommitId());
    }

    public GitHubIssueEventDismissedReviewBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubIssueEventDismissedReviewBuilder reviewId(final long reviewId) {
        this.reviewId = reviewId;
        return this;
    }

    public GitHubIssueEventDismissedReviewBuilder dismissalMessage(final String dismissalMessage) {
        this.dismissalMessage = dismissalMessage;
        return this;
    }

    public GitHubIssueEventDismissedReviewBuilder dismissalCommitId(final String dismissalCommitId) {
        this.dismissalCommitId = dismissalCommitId;
        return this;
    }

    public GitHubIssueEventDismissedReview build() {
        return new GitHubIssueEventDismissedReview(state, reviewId, dismissalMessage, dismissalCommitId);
    }
}
