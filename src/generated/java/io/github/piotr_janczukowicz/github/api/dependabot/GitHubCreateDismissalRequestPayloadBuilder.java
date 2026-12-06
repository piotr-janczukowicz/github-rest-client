package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateDismissalRequestPayloadBuilder {

    private GitHubCreateDismissalRequestDismissedReason dismissedReason;
    private String dismissedComment;

    private GitHubCreateDismissalRequestPayloadBuilder() {}

    public static GitHubCreateDismissalRequestPayloadBuilder builder() {
        return new GitHubCreateDismissalRequestPayloadBuilder();
    }

    public static GitHubCreateDismissalRequestPayloadBuilder builder(final GitHubCreateDismissalRequestPayload from) {
        return new GitHubCreateDismissalRequestPayloadBuilder()
                .dismissedReason(from.dismissedReason())
                .dismissedComment(from.dismissedComment());
    }

    public GitHubCreateDismissalRequestPayloadBuilder dismissedReason(final GitHubCreateDismissalRequestDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubCreateDismissalRequestPayloadBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubCreateDismissalRequestPayload build() {
        return new GitHubCreateDismissalRequestPayload(dismissedReason, dismissedComment);
    }
}
