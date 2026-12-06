package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubApiInsightsRouteStatBuilder {

    private String httpMethod;
    private String apiRoute;
    private Long totalRequestCount;
    private Long rateLimitedRequestCount;
    private Instant lastRateLimitedTimestamp;
    private Instant lastRequestTimestamp;

    private GitHubApiInsightsRouteStatBuilder() {}

    public static GitHubApiInsightsRouteStatBuilder builder() {
        return new GitHubApiInsightsRouteStatBuilder();
    }

    public static GitHubApiInsightsRouteStatBuilder builder(final GitHubApiInsightsRouteStat from) {
        return new GitHubApiInsightsRouteStatBuilder()
                .httpMethod(from.httpMethod())
                .apiRoute(from.apiRoute())
                .totalRequestCount(from.totalRequestCount())
                .rateLimitedRequestCount(from.rateLimitedRequestCount())
                .lastRateLimitedTimestamp(from.lastRateLimitedTimestamp())
                .lastRequestTimestamp(from.lastRequestTimestamp());
    }

    public GitHubApiInsightsRouteStatBuilder httpMethod(final String httpMethod) {
        this.httpMethod = httpMethod;
        return this;
    }

    public GitHubApiInsightsRouteStatBuilder apiRoute(final String apiRoute) {
        this.apiRoute = apiRoute;
        return this;
    }

    public GitHubApiInsightsRouteStatBuilder totalRequestCount(final Long totalRequestCount) {
        this.totalRequestCount = totalRequestCount;
        return this;
    }

    public GitHubApiInsightsRouteStatBuilder rateLimitedRequestCount(final Long rateLimitedRequestCount) {
        this.rateLimitedRequestCount = rateLimitedRequestCount;
        return this;
    }

    public GitHubApiInsightsRouteStatBuilder lastRateLimitedTimestamp(final Instant lastRateLimitedTimestamp) {
        this.lastRateLimitedTimestamp = lastRateLimitedTimestamp;
        return this;
    }

    public GitHubApiInsightsRouteStatBuilder lastRequestTimestamp(final Instant lastRequestTimestamp) {
        this.lastRequestTimestamp = lastRequestTimestamp;
        return this;
    }

    public GitHubApiInsightsRouteStat build() {
        return new GitHubApiInsightsRouteStat(httpMethod, apiRoute, totalRequestCount, rateLimitedRequestCount, lastRateLimitedTimestamp, lastRequestTimestamp);
    }
}
