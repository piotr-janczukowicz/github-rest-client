package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubTrafficBuilder {

    private Instant timestamp;
    private int uniques;
    private int count;

    private GitHubTrafficBuilder() {}

    public static GitHubTrafficBuilder builder() {
        return new GitHubTrafficBuilder();
    }

    public static GitHubTrafficBuilder builder(final GitHubTraffic from) {
        return new GitHubTrafficBuilder()
                .timestamp(from.timestamp())
                .uniques(from.uniques())
                .count(from.count());
    }

    public GitHubTrafficBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitHubTrafficBuilder uniques(final int uniques) {
        this.uniques = uniques;
        return this;
    }

    public GitHubTrafficBuilder count(final int count) {
        this.count = count;
        return this;
    }

    public GitHubTraffic build() {
        return new GitHubTraffic(timestamp, uniques, count);
    }
}
