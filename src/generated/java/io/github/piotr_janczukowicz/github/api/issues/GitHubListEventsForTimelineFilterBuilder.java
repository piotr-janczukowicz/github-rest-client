package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListEventsForTimelineFilterBuilder {

    private String exclude;

    private GitHubListEventsForTimelineFilterBuilder() {}

    public static GitHubListEventsForTimelineFilterBuilder builder() {
        return new GitHubListEventsForTimelineFilterBuilder();
    }

    public static GitHubListEventsForTimelineFilterBuilder builder(final GitHubListEventsForTimelineFilter from) {
        return new GitHubListEventsForTimelineFilterBuilder()
                .exclude(from.exclude());
    }

    public GitHubListEventsForTimelineFilterBuilder exclude(final String exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubListEventsForTimelineFilter build() {
        return new GitHubListEventsForTimelineFilter(exclude);
    }
}
