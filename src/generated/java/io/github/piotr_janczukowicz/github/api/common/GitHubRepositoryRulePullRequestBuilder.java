package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRulePullRequestBuilder {

    private GitHubRepositoryRulePullRequestType type;
    private GitHubRepositoryRulePullRequestParameters parameters;

    private GitHubRepositoryRulePullRequestBuilder() {}

    public static GitHubRepositoryRulePullRequestBuilder builder() {
        return new GitHubRepositoryRulePullRequestBuilder();
    }

    public static GitHubRepositoryRulePullRequestBuilder builder(final GitHubRepositoryRulePullRequest from) {
        return new GitHubRepositoryRulePullRequestBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRulePullRequestBuilder type(final GitHubRepositoryRulePullRequestType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRulePullRequestBuilder parameters(final GitHubRepositoryRulePullRequestParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRulePullRequest build() {
        return new GitHubRepositoryRulePullRequest(type, parameters);
    }
}
