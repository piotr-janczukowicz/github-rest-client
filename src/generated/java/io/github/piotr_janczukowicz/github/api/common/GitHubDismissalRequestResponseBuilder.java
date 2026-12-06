package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubDismissalRequestResponseBuilder {

    private Long id;
    private GitHubDismissalRequestResponseReviewer reviewer;
    private String message;
    private GitHubDismissalRequestResponseStatus status;
    private Instant createdAt;

    private GitHubDismissalRequestResponseBuilder() {}

    public static GitHubDismissalRequestResponseBuilder builder() {
        return new GitHubDismissalRequestResponseBuilder();
    }

    public static GitHubDismissalRequestResponseBuilder builder(final GitHubDismissalRequestResponse from) {
        return new GitHubDismissalRequestResponseBuilder()
                .id(from.id())
                .reviewer(from.reviewer())
                .message(from.message())
                .status(from.status())
                .createdAt(from.createdAt());
    }

    public GitHubDismissalRequestResponseBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubDismissalRequestResponseBuilder reviewer(final GitHubDismissalRequestResponseReviewer reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubDismissalRequestResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubDismissalRequestResponseBuilder status(final GitHubDismissalRequestResponseStatus status) {
        this.status = status;
        return this;
    }

    public GitHubDismissalRequestResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDismissalRequestResponse build() {
        return new GitHubDismissalRequestResponse(id, reviewer, message, status, createdAt);
    }
}
