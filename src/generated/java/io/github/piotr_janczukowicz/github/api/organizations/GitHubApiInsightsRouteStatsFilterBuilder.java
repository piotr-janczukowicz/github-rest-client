package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubApiInsightsRouteStatsFilterBuilder {

    private Instant minTimestamp;
    private Instant maxTimestamp;
    private GitHubDirection direction;
    private List<GitHubApiInsightsRouteStatsSort> sort;
    private String apiRouteSubstring;

    private GitHubApiInsightsRouteStatsFilterBuilder() {}

    public static GitHubApiInsightsRouteStatsFilterBuilder builder() {
        return new GitHubApiInsightsRouteStatsFilterBuilder();
    }

    public static GitHubApiInsightsRouteStatsFilterBuilder builder(final GitHubApiInsightsRouteStatsFilter from) {
        return new GitHubApiInsightsRouteStatsFilterBuilder()
                .minTimestamp(from.minTimestamp())
                .maxTimestamp(from.maxTimestamp())
                .direction(from.direction())
                .sort(from.sort())
                .apiRouteSubstring(from.apiRouteSubstring());
    }

    public GitHubApiInsightsRouteStatsFilterBuilder minTimestamp(final Instant minTimestamp) {
        this.minTimestamp = minTimestamp;
        return this;
    }

    public GitHubApiInsightsRouteStatsFilterBuilder maxTimestamp(final Instant maxTimestamp) {
        this.maxTimestamp = maxTimestamp;
        return this;
    }

    public GitHubApiInsightsRouteStatsFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubApiInsightsRouteStatsFilterBuilder sort(final List<GitHubApiInsightsRouteStatsSort> sort) {
        this.sort = sort;
        return this;
    }

    public GitHubApiInsightsRouteStatsFilterBuilder apiRouteSubstring(final String apiRouteSubstring) {
        this.apiRouteSubstring = apiRouteSubstring;
        return this;
    }

    public GitHubApiInsightsRouteStatsFilter build() {
        return new GitHubApiInsightsRouteStatsFilter(minTimestamp, maxTimestamp, direction, sort, apiRouteSubstring);
    }
}
