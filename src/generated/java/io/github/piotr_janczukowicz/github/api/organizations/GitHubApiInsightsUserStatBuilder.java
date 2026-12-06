package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubApiInsightsUserStatBuilder {

    private String actorType;
    private String actorName;
    private Long actorId;
    private Long integrationId;
    private Long oauthApplicationId;
    private Integer totalRequestCount;
    private Integer rateLimitedRequestCount;
    private Instant lastRateLimitedTimestamp;
    private Instant lastRequestTimestamp;

    private GitHubApiInsightsUserStatBuilder() {}

    public static GitHubApiInsightsUserStatBuilder builder() {
        return new GitHubApiInsightsUserStatBuilder();
    }

    public static GitHubApiInsightsUserStatBuilder builder(final GitHubApiInsightsUserStat from) {
        return new GitHubApiInsightsUserStatBuilder()
                .actorType(from.actorType())
                .actorName(from.actorName())
                .actorId(from.actorId())
                .integrationId(from.integrationId())
                .oauthApplicationId(from.oauthApplicationId())
                .totalRequestCount(from.totalRequestCount())
                .rateLimitedRequestCount(from.rateLimitedRequestCount())
                .lastRateLimitedTimestamp(from.lastRateLimitedTimestamp())
                .lastRequestTimestamp(from.lastRequestTimestamp());
    }

    public GitHubApiInsightsUserStatBuilder actorType(final String actorType) {
        this.actorType = actorType;
        return this;
    }

    public GitHubApiInsightsUserStatBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubApiInsightsUserStatBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubApiInsightsUserStatBuilder integrationId(final Long integrationId) {
        this.integrationId = integrationId;
        return this;
    }

    public GitHubApiInsightsUserStatBuilder oauthApplicationId(final Long oauthApplicationId) {
        this.oauthApplicationId = oauthApplicationId;
        return this;
    }

    public GitHubApiInsightsUserStatBuilder totalRequestCount(final Integer totalRequestCount) {
        this.totalRequestCount = totalRequestCount;
        return this;
    }

    public GitHubApiInsightsUserStatBuilder rateLimitedRequestCount(final Integer rateLimitedRequestCount) {
        this.rateLimitedRequestCount = rateLimitedRequestCount;
        return this;
    }

    public GitHubApiInsightsUserStatBuilder lastRateLimitedTimestamp(final Instant lastRateLimitedTimestamp) {
        this.lastRateLimitedTimestamp = lastRateLimitedTimestamp;
        return this;
    }

    public GitHubApiInsightsUserStatBuilder lastRequestTimestamp(final Instant lastRequestTimestamp) {
        this.lastRequestTimestamp = lastRequestTimestamp;
        return this;
    }

    public GitHubApiInsightsUserStat build() {
        return new GitHubApiInsightsUserStat(actorType, actorName, actorId, integrationId, oauthApplicationId, totalRequestCount, rateLimitedRequestCount, lastRateLimitedTimestamp, lastRequestTimestamp);
    }
}
