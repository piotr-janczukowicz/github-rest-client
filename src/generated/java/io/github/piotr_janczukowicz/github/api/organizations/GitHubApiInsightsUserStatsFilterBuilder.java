package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubApiInsightsUserStatsFilterBuilder {

    private Instant minTimestamp;
    private Instant maxTimestamp;
    private GitHubDirection direction;
    private List<GitHubApiInsightsSort> sort;
    private String actorNameSubstring;

    private GitHubApiInsightsUserStatsFilterBuilder() {}

    public static GitHubApiInsightsUserStatsFilterBuilder builder() {
        return new GitHubApiInsightsUserStatsFilterBuilder();
    }

    public static GitHubApiInsightsUserStatsFilterBuilder builder(final GitHubApiInsightsUserStatsFilter from) {
        return new GitHubApiInsightsUserStatsFilterBuilder()
                .minTimestamp(from.minTimestamp())
                .maxTimestamp(from.maxTimestamp())
                .direction(from.direction())
                .sort(from.sort())
                .actorNameSubstring(from.actorNameSubstring());
    }

    public GitHubApiInsightsUserStatsFilterBuilder minTimestamp(final Instant minTimestamp) {
        this.minTimestamp = minTimestamp;
        return this;
    }

    public GitHubApiInsightsUserStatsFilterBuilder maxTimestamp(final Instant maxTimestamp) {
        this.maxTimestamp = maxTimestamp;
        return this;
    }

    public GitHubApiInsightsUserStatsFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubApiInsightsUserStatsFilterBuilder sort(final List<GitHubApiInsightsSort> sort) {
        this.sort = sort;
        return this;
    }

    public GitHubApiInsightsUserStatsFilterBuilder actorNameSubstring(final String actorNameSubstring) {
        this.actorNameSubstring = actorNameSubstring;
        return this;
    }

    public GitHubApiInsightsUserStatsFilter build() {
        return new GitHubApiInsightsUserStatsFilter(minTimestamp, maxTimestamp, direction, sort, actorNameSubstring);
    }
}
