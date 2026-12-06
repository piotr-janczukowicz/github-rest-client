package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCopilotCodeReviewBuilder {

    private GitHubRepositoryRuleCopilotCodeReviewType type;
    private GitHubRepositoryRuleCopilotCodeReviewParameters parameters;

    private GitHubRepositoryRuleCopilotCodeReviewBuilder() {}

    public static GitHubRepositoryRuleCopilotCodeReviewBuilder builder() {
        return new GitHubRepositoryRuleCopilotCodeReviewBuilder();
    }

    public static GitHubRepositoryRuleCopilotCodeReviewBuilder builder(final GitHubRepositoryRuleCopilotCodeReview from) {
        return new GitHubRepositoryRuleCopilotCodeReviewBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleCopilotCodeReviewBuilder type(final GitHubRepositoryRuleCopilotCodeReviewType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCopilotCodeReviewBuilder parameters(final GitHubRepositoryRuleCopilotCodeReviewParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCopilotCodeReview build() {
        return new GitHubRepositoryRuleCopilotCodeReview(type, parameters);
    }
}
