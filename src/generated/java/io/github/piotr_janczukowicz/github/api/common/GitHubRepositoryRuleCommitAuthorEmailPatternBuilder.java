package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCommitAuthorEmailPatternBuilder {

    private GitHubRepositoryRuleCommitAuthorEmailPatternType type;
    private GitHubRepositoryRuleCommitAuthorEmailPatternParameters parameters;

    private GitHubRepositoryRuleCommitAuthorEmailPatternBuilder() {}

    public static GitHubRepositoryRuleCommitAuthorEmailPatternBuilder builder() {
        return new GitHubRepositoryRuleCommitAuthorEmailPatternBuilder();
    }

    public static GitHubRepositoryRuleCommitAuthorEmailPatternBuilder builder(final GitHubRepositoryRuleCommitAuthorEmailPattern from) {
        return new GitHubRepositoryRuleCommitAuthorEmailPatternBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternBuilder type(final GitHubRepositoryRuleCommitAuthorEmailPatternType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternBuilder parameters(final GitHubRepositoryRuleCommitAuthorEmailPatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPattern build() {
        return new GitHubRepositoryRuleCommitAuthorEmailPattern(type, parameters);
    }
}
