package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReviewDismissalRequestPayloadBuilder {

    private GitHubReviewDismissalRequestStatus status;
    private String message;

    private GitHubReviewDismissalRequestPayloadBuilder() {}

    public static GitHubReviewDismissalRequestPayloadBuilder builder() {
        return new GitHubReviewDismissalRequestPayloadBuilder();
    }

    public static GitHubReviewDismissalRequestPayloadBuilder builder(final GitHubReviewDismissalRequestPayload from) {
        return new GitHubReviewDismissalRequestPayloadBuilder()
                .status(from.status())
                .message(from.message());
    }

    public GitHubReviewDismissalRequestPayloadBuilder status(final GitHubReviewDismissalRequestStatus status) {
        this.status = status;
        return this;
    }

    public GitHubReviewDismissalRequestPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubReviewDismissalRequestPayload build() {
        return new GitHubReviewDismissalRequestPayload(status, message);
    }
}
