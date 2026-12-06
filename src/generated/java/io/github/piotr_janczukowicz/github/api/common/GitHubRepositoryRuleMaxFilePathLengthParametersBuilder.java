package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleMaxFilePathLengthParametersBuilder {

    private int maxFilePathLength;

    private GitHubRepositoryRuleMaxFilePathLengthParametersBuilder() {}

    public static GitHubRepositoryRuleMaxFilePathLengthParametersBuilder builder() {
        return new GitHubRepositoryRuleMaxFilePathLengthParametersBuilder();
    }

    public static GitHubRepositoryRuleMaxFilePathLengthParametersBuilder builder(final GitHubRepositoryRuleMaxFilePathLengthParameters from) {
        return new GitHubRepositoryRuleMaxFilePathLengthParametersBuilder()
                .maxFilePathLength(from.maxFilePathLength());
    }

    public GitHubRepositoryRuleMaxFilePathLengthParametersBuilder maxFilePathLength(final int maxFilePathLength) {
        this.maxFilePathLength = maxFilePathLength;
        return this;
    }

    public GitHubRepositoryRuleMaxFilePathLengthParameters build() {
        return new GitHubRepositoryRuleMaxFilePathLengthParameters(maxFilePathLength);
    }
}
