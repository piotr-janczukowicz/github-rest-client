package io.github.piotr_janczukowicz.github.api.ratelimit;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRateLimitBuilder {

    private int limit;
    private int remaining;
    private long reset;
    private int used;

    private GitHubRateLimitBuilder() {}

    public static GitHubRateLimitBuilder builder() {
        return new GitHubRateLimitBuilder();
    }

    public static GitHubRateLimitBuilder builder(final GitHubRateLimit from) {
        return new GitHubRateLimitBuilder()
                .limit(from.limit())
                .remaining(from.remaining())
                .reset(from.reset())
                .used(from.used());
    }

    public GitHubRateLimitBuilder limit(final int limit) {
        this.limit = limit;
        return this;
    }

    public GitHubRateLimitBuilder remaining(final int remaining) {
        this.remaining = remaining;
        return this;
    }

    public GitHubRateLimitBuilder reset(final long reset) {
        this.reset = reset;
        return this;
    }

    public GitHubRateLimitBuilder used(final int used) {
        this.used = used;
        return this;
    }

    public GitHubRateLimit build() {
        return new GitHubRateLimit(limit, remaining, reset, used);
    }
}
