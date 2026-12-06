package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleBranchNamePatternParametersBuilder {

    private String name;
    private Boolean negate;
    private GitHubRepositoryRulePatternOperator operator;
    private String pattern;

    private GitHubRepositoryRuleBranchNamePatternParametersBuilder() {}

    public static GitHubRepositoryRuleBranchNamePatternParametersBuilder builder() {
        return new GitHubRepositoryRuleBranchNamePatternParametersBuilder();
    }

    public static GitHubRepositoryRuleBranchNamePatternParametersBuilder builder(final GitHubRepositoryRuleBranchNamePatternParameters from) {
        return new GitHubRepositoryRuleBranchNamePatternParametersBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubRepositoryRuleBranchNamePatternParametersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePatternParametersBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePatternParametersBuilder operator(final GitHubRepositoryRulePatternOperator operator) {
        this.operator = operator;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePatternParametersBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePatternParameters build() {
        return new GitHubRepositoryRuleBranchNamePatternParameters(name, negate, operator, pattern);
    }
}
