package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;

@Generated
public final class GitHubTimelineEventSourceBuilder {

    private String type;
    private GitHubIssue issue;

    private GitHubTimelineEventSourceBuilder() {}

    public static GitHubTimelineEventSourceBuilder builder() {
        return new GitHubTimelineEventSourceBuilder();
    }

    public static GitHubTimelineEventSourceBuilder builder(final GitHubTimelineEventSource from) {
        return new GitHubTimelineEventSourceBuilder()
                .type(from.type())
                .issue(from.issue());
    }

    public GitHubTimelineEventSourceBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubTimelineEventSourceBuilder issue(final GitHubIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubTimelineEventSource build() {
        return new GitHubTimelineEventSource(type, issue);
    }
}
