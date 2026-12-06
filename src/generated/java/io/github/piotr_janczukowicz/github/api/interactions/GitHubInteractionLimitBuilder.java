package io.github.piotr_janczukowicz.github.api.interactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubInteractionLimitBuilder {

    private GitHubInteractionGroup limit;
    private GitHubInteractionExpiry expiry;

    private GitHubInteractionLimitBuilder() {}

    public static GitHubInteractionLimitBuilder builder() {
        return new GitHubInteractionLimitBuilder();
    }

    public static GitHubInteractionLimitBuilder builder(final GitHubInteractionLimit from) {
        return new GitHubInteractionLimitBuilder()
                .limit(from.limit())
                .expiry(from.expiry());
    }

    public GitHubInteractionLimitBuilder limit(final GitHubInteractionGroup limit) {
        this.limit = limit;
        return this;
    }

    public GitHubInteractionLimitBuilder expiry(final GitHubInteractionExpiry expiry) {
        this.expiry = expiry;
        return this;
    }

    public GitHubInteractionLimit build() {
        return new GitHubInteractionLimit(limit, expiry);
    }
}
