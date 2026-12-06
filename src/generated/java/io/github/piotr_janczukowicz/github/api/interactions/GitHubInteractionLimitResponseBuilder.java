package io.github.piotr_janczukowicz.github.api.interactions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubInteractionLimitResponseBuilder {

    private GitHubInteractionGroup limit;
    private String origin;
    private Instant expiresAt;

    private GitHubInteractionLimitResponseBuilder() {}

    public static GitHubInteractionLimitResponseBuilder builder() {
        return new GitHubInteractionLimitResponseBuilder();
    }

    public static GitHubInteractionLimitResponseBuilder builder(final GitHubInteractionLimitResponse from) {
        return new GitHubInteractionLimitResponseBuilder()
                .limit(from.limit())
                .origin(from.origin())
                .expiresAt(from.expiresAt());
    }

    public GitHubInteractionLimitResponseBuilder limit(final GitHubInteractionGroup limit) {
        this.limit = limit;
        return this;
    }

    public GitHubInteractionLimitResponseBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitHubInteractionLimitResponseBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubInteractionLimitResponse build() {
        return new GitHubInteractionLimitResponse(limit, origin, expiresAt);
    }
}
