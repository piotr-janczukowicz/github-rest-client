package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCommitterEmailPatternBuilder {

    private GitHubRepositoryRuleCommitterEmailPatternType type;
    private GitHubRepositoryRuleCommitterEmailPatternParameters parameters;

    private GitHubRepositoryRuleCommitterEmailPatternBuilder() {}

    public static GitHubRepositoryRuleCommitterEmailPatternBuilder builder() {
        return new GitHubRepositoryRuleCommitterEmailPatternBuilder();
    }

    public static GitHubRepositoryRuleCommitterEmailPatternBuilder builder(final GitHubRepositoryRuleCommitterEmailPattern from) {
        return new GitHubRepositoryRuleCommitterEmailPatternBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleCommitterEmailPatternBuilder type(final GitHubRepositoryRuleCommitterEmailPatternType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPatternBuilder parameters(final GitHubRepositoryRuleCommitterEmailPatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPattern build() {
        return new GitHubRepositoryRuleCommitterEmailPattern(type, parameters);
    }
}
