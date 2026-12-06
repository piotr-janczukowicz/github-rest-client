package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReviewDismissalRequestResultBuilder {

    private Long dismissalReviewId;

    private GitHubReviewDismissalRequestResultBuilder() {}

    public static GitHubReviewDismissalRequestResultBuilder builder() {
        return new GitHubReviewDismissalRequestResultBuilder();
    }

    public static GitHubReviewDismissalRequestResultBuilder builder(final GitHubReviewDismissalRequestResult from) {
        return new GitHubReviewDismissalRequestResultBuilder()
                .dismissalReviewId(from.dismissalReviewId());
    }

    public GitHubReviewDismissalRequestResultBuilder dismissalReviewId(final Long dismissalReviewId) {
        this.dismissalReviewId = dismissalReviewId;
        return this;
    }

    public GitHubReviewDismissalRequestResult build() {
        return new GitHubReviewDismissalRequestResult(dismissalReviewId);
    }
}
