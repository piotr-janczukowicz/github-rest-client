package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubApiInsightsTimeWindowFilterBuilder {

    private Instant minTimestamp;
    private Instant maxTimestamp;

    private GitHubApiInsightsTimeWindowFilterBuilder() {}

    public static GitHubApiInsightsTimeWindowFilterBuilder builder() {
        return new GitHubApiInsightsTimeWindowFilterBuilder();
    }

    public static GitHubApiInsightsTimeWindowFilterBuilder builder(final GitHubApiInsightsTimeWindowFilter from) {
        return new GitHubApiInsightsTimeWindowFilterBuilder()
                .minTimestamp(from.minTimestamp())
                .maxTimestamp(from.maxTimestamp());
    }

    public GitHubApiInsightsTimeWindowFilterBuilder minTimestamp(final Instant minTimestamp) {
        this.minTimestamp = minTimestamp;
        return this;
    }

    public GitHubApiInsightsTimeWindowFilterBuilder maxTimestamp(final Instant maxTimestamp) {
        this.maxTimestamp = maxTimestamp;
        return this;
    }

    public GitHubApiInsightsTimeWindowFilter build() {
        return new GitHubApiInsightsTimeWindowFilter(minTimestamp, maxTimestamp);
    }
}
