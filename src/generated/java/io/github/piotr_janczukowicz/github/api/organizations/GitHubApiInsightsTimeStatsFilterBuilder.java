package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubApiInsightsTimeStatsFilterBuilder {

    private Instant minTimestamp;
    private Instant maxTimestamp;
    private String timestampIncrement;

    private GitHubApiInsightsTimeStatsFilterBuilder() {}

    public static GitHubApiInsightsTimeStatsFilterBuilder builder() {
        return new GitHubApiInsightsTimeStatsFilterBuilder();
    }

    public static GitHubApiInsightsTimeStatsFilterBuilder builder(final GitHubApiInsightsTimeStatsFilter from) {
        return new GitHubApiInsightsTimeStatsFilterBuilder()
                .minTimestamp(from.minTimestamp())
                .maxTimestamp(from.maxTimestamp())
                .timestampIncrement(from.timestampIncrement());
    }

    public GitHubApiInsightsTimeStatsFilterBuilder minTimestamp(final Instant minTimestamp) {
        this.minTimestamp = minTimestamp;
        return this;
    }

    public GitHubApiInsightsTimeStatsFilterBuilder maxTimestamp(final Instant maxTimestamp) {
        this.maxTimestamp = maxTimestamp;
        return this;
    }

    public GitHubApiInsightsTimeStatsFilterBuilder timestampIncrement(final String timestampIncrement) {
        this.timestampIncrement = timestampIncrement;
        return this;
    }

    public GitHubApiInsightsTimeStatsFilter build() {
        return new GitHubApiInsightsTimeStatsFilter(minTimestamp, maxTimestamp, timestampIncrement);
    }
}
