package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRuleSuitePullRequestBuilder {

    private GitHubRuleSuitePullRequestMetadata pullRequest;

    private GitHubRuleSuitePullRequestBuilder() {}

    public static GitHubRuleSuitePullRequestBuilder builder() {
        return new GitHubRuleSuitePullRequestBuilder();
    }

    public static GitHubRuleSuitePullRequestBuilder builder(final GitHubRuleSuitePullRequest from) {
        return new GitHubRuleSuitePullRequestBuilder()
                .pullRequest(from.pullRequest());
    }

    public GitHubRuleSuitePullRequestBuilder pullRequest(final GitHubRuleSuitePullRequestMetadata pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubRuleSuitePullRequest build() {
        return new GitHubRuleSuitePullRequest(pullRequest);
    }
}
