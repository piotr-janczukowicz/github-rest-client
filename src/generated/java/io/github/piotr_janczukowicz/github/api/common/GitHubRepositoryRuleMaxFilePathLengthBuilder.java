package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleMaxFilePathLengthBuilder {

    private GitHubRepositoryRuleMaxFilePathLengthType type;
    private GitHubRepositoryRuleMaxFilePathLengthParameters parameters;

    private GitHubRepositoryRuleMaxFilePathLengthBuilder() {}

    public static GitHubRepositoryRuleMaxFilePathLengthBuilder builder() {
        return new GitHubRepositoryRuleMaxFilePathLengthBuilder();
    }

    public static GitHubRepositoryRuleMaxFilePathLengthBuilder builder(final GitHubRepositoryRuleMaxFilePathLength from) {
        return new GitHubRepositoryRuleMaxFilePathLengthBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleMaxFilePathLengthBuilder type(final GitHubRepositoryRuleMaxFilePathLengthType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleMaxFilePathLengthBuilder parameters(final GitHubRepositoryRuleMaxFilePathLengthParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleMaxFilePathLength build() {
        return new GitHubRepositoryRuleMaxFilePathLength(type, parameters);
    }
}
