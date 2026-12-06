package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubBypassResponseBuilder {

    private Long id;
    private GitHubBypassResponseReviewer reviewer;
    private GitHubBypassResponseStatus status;
    private Instant createdAt;

    private GitHubBypassResponseBuilder() {}

    public static GitHubBypassResponseBuilder builder() {
        return new GitHubBypassResponseBuilder();
    }

    public static GitHubBypassResponseBuilder builder(final GitHubBypassResponse from) {
        return new GitHubBypassResponseBuilder()
                .id(from.id())
                .reviewer(from.reviewer())
                .status(from.status())
                .createdAt(from.createdAt());
    }

    public GitHubBypassResponseBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubBypassResponseBuilder reviewer(final GitHubBypassResponseReviewer reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubBypassResponseBuilder status(final GitHubBypassResponseStatus status) {
        this.status = status;
        return this;
    }

    public GitHubBypassResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubBypassResponse build() {
        return new GitHubBypassResponse(id, reviewer, status, createdAt);
    }
}
