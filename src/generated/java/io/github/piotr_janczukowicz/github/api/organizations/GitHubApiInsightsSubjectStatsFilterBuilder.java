package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubApiInsightsSubjectStatsFilterBuilder {

    private Instant minTimestamp;
    private Instant maxTimestamp;
    private GitHubDirection direction;
    private List<GitHubApiInsightsSort> sort;
    private String subjectNameSubstring;

    private GitHubApiInsightsSubjectStatsFilterBuilder() {}

    public static GitHubApiInsightsSubjectStatsFilterBuilder builder() {
        return new GitHubApiInsightsSubjectStatsFilterBuilder();
    }

    public static GitHubApiInsightsSubjectStatsFilterBuilder builder(final GitHubApiInsightsSubjectStatsFilter from) {
        return new GitHubApiInsightsSubjectStatsFilterBuilder()
                .minTimestamp(from.minTimestamp())
                .maxTimestamp(from.maxTimestamp())
                .direction(from.direction())
                .sort(from.sort())
                .subjectNameSubstring(from.subjectNameSubstring());
    }

    public GitHubApiInsightsSubjectStatsFilterBuilder minTimestamp(final Instant minTimestamp) {
        this.minTimestamp = minTimestamp;
        return this;
    }

    public GitHubApiInsightsSubjectStatsFilterBuilder maxTimestamp(final Instant maxTimestamp) {
        this.maxTimestamp = maxTimestamp;
        return this;
    }

    public GitHubApiInsightsSubjectStatsFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubApiInsightsSubjectStatsFilterBuilder sort(final List<GitHubApiInsightsSort> sort) {
        this.sort = sort;
        return this;
    }

    public GitHubApiInsightsSubjectStatsFilterBuilder subjectNameSubstring(final String subjectNameSubstring) {
        this.subjectNameSubstring = subjectNameSubstring;
        return this;
    }

    public GitHubApiInsightsSubjectStatsFilter build() {
        return new GitHubApiInsightsSubjectStatsFilter(minTimestamp, maxTimestamp, direction, sort, subjectNameSubstring);
    }
}
