package io.github.piotr_janczukowicz.github.api.interactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestCreationCapBuilder {

    private boolean enabled;
    private int maxOpenPullRequests;
    private boolean includeDrafts;

    private GitHubPullRequestCreationCapBuilder() {}

    public static GitHubPullRequestCreationCapBuilder builder() {
        return new GitHubPullRequestCreationCapBuilder();
    }

    public static GitHubPullRequestCreationCapBuilder builder(final GitHubPullRequestCreationCap from) {
        return new GitHubPullRequestCreationCapBuilder()
                .enabled(from.enabled())
                .maxOpenPullRequests(from.maxOpenPullRequests())
                .includeDrafts(from.includeDrafts());
    }

    public GitHubPullRequestCreationCapBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubPullRequestCreationCapBuilder maxOpenPullRequests(final int maxOpenPullRequests) {
        this.maxOpenPullRequests = maxOpenPullRequests;
        return this;
    }

    public GitHubPullRequestCreationCapBuilder includeDrafts(final boolean includeDrafts) {
        this.includeDrafts = includeDrafts;
        return this;
    }

    public GitHubPullRequestCreationCap build() {
        return new GitHubPullRequestCreationCap(enabled, maxOpenPullRequests, includeDrafts);
    }
}
