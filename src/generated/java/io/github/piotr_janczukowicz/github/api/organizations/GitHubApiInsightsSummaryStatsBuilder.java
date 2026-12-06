package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubApiInsightsSummaryStatsBuilder {

    private Long totalRequestCount;
    private Long rateLimitedRequestCount;

    private GitHubApiInsightsSummaryStatsBuilder() {}

    public static GitHubApiInsightsSummaryStatsBuilder builder() {
        return new GitHubApiInsightsSummaryStatsBuilder();
    }

    public static GitHubApiInsightsSummaryStatsBuilder builder(final GitHubApiInsightsSummaryStats from) {
        return new GitHubApiInsightsSummaryStatsBuilder()
                .totalRequestCount(from.totalRequestCount())
                .rateLimitedRequestCount(from.rateLimitedRequestCount());
    }

    public GitHubApiInsightsSummaryStatsBuilder totalRequestCount(final Long totalRequestCount) {
        this.totalRequestCount = totalRequestCount;
        return this;
    }

    public GitHubApiInsightsSummaryStatsBuilder rateLimitedRequestCount(final Long rateLimitedRequestCount) {
        this.rateLimitedRequestCount = rateLimitedRequestCount;
        return this;
    }

    public GitHubApiInsightsSummaryStats build() {
        return new GitHubApiInsightsSummaryStats(totalRequestCount, rateLimitedRequestCount);
    }
}
