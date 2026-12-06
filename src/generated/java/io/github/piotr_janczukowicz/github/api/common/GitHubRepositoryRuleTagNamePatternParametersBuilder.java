package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleTagNamePatternParametersBuilder {

    private String name;
    private Boolean negate;
    private GitHubRepositoryRulePatternOperator operator;
    private String pattern;

    private GitHubRepositoryRuleTagNamePatternParametersBuilder() {}

    public static GitHubRepositoryRuleTagNamePatternParametersBuilder builder() {
        return new GitHubRepositoryRuleTagNamePatternParametersBuilder();
    }

    public static GitHubRepositoryRuleTagNamePatternParametersBuilder builder(final GitHubRepositoryRuleTagNamePatternParameters from) {
        return new GitHubRepositoryRuleTagNamePatternParametersBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubRepositoryRuleTagNamePatternParametersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryRuleTagNamePatternParametersBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubRepositoryRuleTagNamePatternParametersBuilder operator(final GitHubRepositoryRulePatternOperator operator) {
        this.operator = operator;
        return this;
    }

    public GitHubRepositoryRuleTagNamePatternParametersBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubRepositoryRuleTagNamePatternParameters build() {
        return new GitHubRepositoryRuleTagNamePatternParameters(name, negate, operator, pattern);
    }
}
