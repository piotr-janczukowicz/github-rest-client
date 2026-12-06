package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueEventMilestoneBuilder {

    private String title;

    private GitHubIssueEventMilestoneBuilder() {}

    public static GitHubIssueEventMilestoneBuilder builder() {
        return new GitHubIssueEventMilestoneBuilder();
    }

    public static GitHubIssueEventMilestoneBuilder builder(final GitHubIssueEventMilestone from) {
        return new GitHubIssueEventMilestoneBuilder()
                .title(from.title());
    }

    public GitHubIssueEventMilestoneBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubIssueEventMilestone build() {
        return new GitHubIssueEventMilestone(title);
    }
}
