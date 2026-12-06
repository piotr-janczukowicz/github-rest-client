package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReviewBypassRequestPayloadBuilder {

    private GitHubReviewBypassRequestStatus status;
    private String message;

    private GitHubReviewBypassRequestPayloadBuilder() {}

    public static GitHubReviewBypassRequestPayloadBuilder builder() {
        return new GitHubReviewBypassRequestPayloadBuilder();
    }

    public static GitHubReviewBypassRequestPayloadBuilder builder(final GitHubReviewBypassRequestPayload from) {
        return new GitHubReviewBypassRequestPayloadBuilder()
                .status(from.status())
                .message(from.message());
    }

    public GitHubReviewBypassRequestPayloadBuilder status(final GitHubReviewBypassRequestStatus status) {
        this.status = status;
        return this;
    }

    public GitHubReviewBypassRequestPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubReviewBypassRequestPayload build() {
        return new GitHubReviewBypassRequestPayload(status, message);
    }
}
