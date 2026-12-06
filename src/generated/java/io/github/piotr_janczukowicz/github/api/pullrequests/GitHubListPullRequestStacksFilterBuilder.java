package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListPullRequestStacksFilterBuilder {

    private Integer pullRequest;

    private GitHubListPullRequestStacksFilterBuilder() {}

    public static GitHubListPullRequestStacksFilterBuilder builder() {
        return new GitHubListPullRequestStacksFilterBuilder();
    }

    public static GitHubListPullRequestStacksFilterBuilder builder(final GitHubListPullRequestStacksFilter from) {
        return new GitHubListPullRequestStacksFilterBuilder()
                .pullRequest(from.pullRequest());
    }

    public GitHubListPullRequestStacksFilterBuilder pullRequest(final Integer pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubListPullRequestStacksFilter build() {
        return new GitHubListPullRequestStacksFilter(pullRequest);
    }
}
