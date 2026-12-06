package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder {

    private String name;
    private Boolean negate;
    private GitHubRepositoryRulePatternOperator operator;
    private String pattern;

    private GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder() {}

    public static GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder builder() {
        return new GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder();
    }

    public static GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder builder(final GitHubRepositoryRuleCommitAuthorEmailPatternParameters from) {
        return new GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder operator(final GitHubRepositoryRulePatternOperator operator) {
        this.operator = operator;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternParametersBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternParameters build() {
        return new GitHubRepositoryRuleCommitAuthorEmailPatternParameters(name, negate, operator, pattern);
    }
}
