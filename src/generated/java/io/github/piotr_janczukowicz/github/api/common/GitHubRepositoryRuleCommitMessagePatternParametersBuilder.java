package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCommitMessagePatternParametersBuilder {

    private String name;
    private Boolean negate;
    private GitHubRepositoryRulePatternOperator operator;
    private String pattern;

    private GitHubRepositoryRuleCommitMessagePatternParametersBuilder() {}

    public static GitHubRepositoryRuleCommitMessagePatternParametersBuilder builder() {
        return new GitHubRepositoryRuleCommitMessagePatternParametersBuilder();
    }

    public static GitHubRepositoryRuleCommitMessagePatternParametersBuilder builder(final GitHubRepositoryRuleCommitMessagePatternParameters from) {
        return new GitHubRepositoryRuleCommitMessagePatternParametersBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubRepositoryRuleCommitMessagePatternParametersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePatternParametersBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePatternParametersBuilder operator(final GitHubRepositoryRulePatternOperator operator) {
        this.operator = operator;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePatternParametersBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePatternParameters build() {
        return new GitHubRepositoryRuleCommitMessagePatternParameters(name, negate, operator, pattern);
    }
}
