package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCommitterEmailPatternParametersBuilder {

    private String name;
    private Boolean negate;
    private GitHubRepositoryRulePatternOperator operator;
    private String pattern;

    private GitHubRepositoryRuleCommitterEmailPatternParametersBuilder() {}

    public static GitHubRepositoryRuleCommitterEmailPatternParametersBuilder builder() {
        return new GitHubRepositoryRuleCommitterEmailPatternParametersBuilder();
    }

    public static GitHubRepositoryRuleCommitterEmailPatternParametersBuilder builder(final GitHubRepositoryRuleCommitterEmailPatternParameters from) {
        return new GitHubRepositoryRuleCommitterEmailPatternParametersBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubRepositoryRuleCommitterEmailPatternParametersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPatternParametersBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPatternParametersBuilder operator(final GitHubRepositoryRulePatternOperator operator) {
        this.operator = operator;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPatternParametersBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPatternParameters build() {
        return new GitHubRepositoryRuleCommitterEmailPatternParameters(name, negate, operator, pattern);
    }
}
