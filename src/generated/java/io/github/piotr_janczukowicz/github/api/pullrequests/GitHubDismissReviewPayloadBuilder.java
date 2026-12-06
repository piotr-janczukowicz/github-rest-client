package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDismissReviewPayloadBuilder {

    private String message;
    private GitHubDismissReviewEvent event;

    private GitHubDismissReviewPayloadBuilder() {}

    public static GitHubDismissReviewPayloadBuilder builder() {
        return new GitHubDismissReviewPayloadBuilder();
    }

    public static GitHubDismissReviewPayloadBuilder builder(final GitHubDismissReviewPayload from) {
        return new GitHubDismissReviewPayloadBuilder()
                .message(from.message())
                .event(from.event());
    }

    public GitHubDismissReviewPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubDismissReviewPayloadBuilder event(final GitHubDismissReviewEvent event) {
        this.event = event;
        return this;
    }

    public GitHubDismissReviewPayload build() {
        return new GitHubDismissReviewPayload(message, event);
    }
}
