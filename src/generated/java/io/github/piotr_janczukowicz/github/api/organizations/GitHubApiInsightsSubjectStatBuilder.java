package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubApiInsightsSubjectStatBuilder {

    private String subjectType;
    private String subjectName;
    private Long subjectId;
    private Integer totalRequestCount;
    private Integer rateLimitedRequestCount;
    private Instant lastRateLimitedTimestamp;
    private Instant lastRequestTimestamp;

    private GitHubApiInsightsSubjectStatBuilder() {}

    public static GitHubApiInsightsSubjectStatBuilder builder() {
        return new GitHubApiInsightsSubjectStatBuilder();
    }

    public static GitHubApiInsightsSubjectStatBuilder builder(final GitHubApiInsightsSubjectStat from) {
        return new GitHubApiInsightsSubjectStatBuilder()
                .subjectType(from.subjectType())
                .subjectName(from.subjectName())
                .subjectId(from.subjectId())
                .totalRequestCount(from.totalRequestCount())
                .rateLimitedRequestCount(from.rateLimitedRequestCount())
                .lastRateLimitedTimestamp(from.lastRateLimitedTimestamp())
                .lastRequestTimestamp(from.lastRequestTimestamp());
    }

    public GitHubApiInsightsSubjectStatBuilder subjectType(final String subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public GitHubApiInsightsSubjectStatBuilder subjectName(final String subjectName) {
        this.subjectName = subjectName;
        return this;
    }

    public GitHubApiInsightsSubjectStatBuilder subjectId(final Long subjectId) {
        this.subjectId = subjectId;
        return this;
    }

    public GitHubApiInsightsSubjectStatBuilder totalRequestCount(final Integer totalRequestCount) {
        this.totalRequestCount = totalRequestCount;
        return this;
    }

    public GitHubApiInsightsSubjectStatBuilder rateLimitedRequestCount(final Integer rateLimitedRequestCount) {
        this.rateLimitedRequestCount = rateLimitedRequestCount;
        return this;
    }

    public GitHubApiInsightsSubjectStatBuilder lastRateLimitedTimestamp(final Instant lastRateLimitedTimestamp) {
        this.lastRateLimitedTimestamp = lastRateLimitedTimestamp;
        return this;
    }

    public GitHubApiInsightsSubjectStatBuilder lastRequestTimestamp(final Instant lastRequestTimestamp) {
        this.lastRequestTimestamp = lastRequestTimestamp;
        return this;
    }

    public GitHubApiInsightsSubjectStat build() {
        return new GitHubApiInsightsSubjectStat(subjectType, subjectName, subjectId, totalRequestCount, rateLimitedRequestCount, lastRateLimitedTimestamp, lastRequestTimestamp);
    }
}
