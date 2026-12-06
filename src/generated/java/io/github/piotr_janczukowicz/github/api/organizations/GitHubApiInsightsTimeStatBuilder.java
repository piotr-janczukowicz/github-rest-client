package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubApiInsightsTimeStatBuilder {

    private Instant timestamp;
    private Long totalRequestCount;
    private Long rateLimitedRequestCount;

    private GitHubApiInsightsTimeStatBuilder() {}

    public static GitHubApiInsightsTimeStatBuilder builder() {
        return new GitHubApiInsightsTimeStatBuilder();
    }

    public static GitHubApiInsightsTimeStatBuilder builder(final GitHubApiInsightsTimeStat from) {
        return new GitHubApiInsightsTimeStatBuilder()
                .timestamp(from.timestamp())
                .totalRequestCount(from.totalRequestCount())
                .rateLimitedRequestCount(from.rateLimitedRequestCount());
    }

    public GitHubApiInsightsTimeStatBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitHubApiInsightsTimeStatBuilder totalRequestCount(final Long totalRequestCount) {
        this.totalRequestCount = totalRequestCount;
        return this;
    }

    public GitHubApiInsightsTimeStatBuilder rateLimitedRequestCount(final Long rateLimitedRequestCount) {
        this.rateLimitedRequestCount = rateLimitedRequestCount;
        return this;
    }

    public GitHubApiInsightsTimeStat build() {
        return new GitHubApiInsightsTimeStat(timestamp, totalRequestCount, rateLimitedRequestCount);
    }
}
